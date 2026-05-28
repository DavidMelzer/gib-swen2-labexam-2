import React, { useState } from 'react';
import { vitalSignService } from '../services/vitalSignService';
import { Activity, AlertCircle, CheckCircle2 } from 'lucide-react';

const VitalSignForm = ({ patientId, onVitalRecorded }) => {
  const [type, setType] = useState('HR');
  const [value, setValue] = useState('');
  const [unit, setUnit] = useState('bpm');
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState(null);
  const [success, setSuccess] = useState(false);

  const units = {
    HR: 'bpm',
    BP: 'mmHg',
    O2SAT: '%',
    TEMP: '°C'
  };

  const handleTypeChange = (newType) => {
    setType(newType);
    setUnit(units[newType]);
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    setLoading(true);
    setError(null);
    setSuccess(false);

    if (!value) {
      setError("Value is required");
      setLoading(false);
      return;
    }

    try {
      const dto = { type, value: parseFloat(value), unit };
      await vitalSignService.recordVital(patientId, dto);
      setValue('');
      setSuccess(true);
      onVitalRecorded();
      setTimeout(() => setSuccess(false), 3000);
    } catch (err) {
      setError(err.message);
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="bg-card text-card-foreground rounded-lg border shadow-sm p-6">
      <div className="flex items-center gap-2 mb-4">
        <Activity className="h-5 w-5 text-primary" />
        <h3 className="text-lg font-semibold">Record Vital Sign</h3>
      </div>
      
      <form onSubmit={handleSubmit} className="space-y-4">
        <div className="space-y-2">
          <label className="text-sm font-medium leading-none">Type</label>
          <select 
            className="flex h-10 w-full rounded-md border border-input bg-background px-3 py-2 text-sm ring-offset-background focus-visible:outline-none focus-visible:ring-2 focus-visible:ring-ring focus-visible:ring-offset-2"
            value={type} 
            onChange={(e) => handleTypeChange(e.target.value)}
          >
            <option value="HR">Heart Rate</option>
            <option value="BP">Blood Pressure</option>
            <option value="O2SAT">O2 Saturation</option>
            <option value="TEMP">Temperature</option>
          </select>
        </div>

        <div className="grid grid-cols-2 gap-4">
          <div className="space-y-2">
            <label className="text-sm font-medium leading-none">Value</label>
            <input 
              type="number" 
              step="0.1" 
              className="flex h-10 w-full rounded-md border border-input bg-background px-3 py-2 text-sm ring-offset-background file:border-0 file:bg-transparent file:text-sm file:font-medium placeholder:text-muted-foreground focus-visible:outline-none focus-visible:ring-2 focus-visible:ring-ring focus-visible:ring-offset-2 disabled:cursor-not-allowed disabled:opacity-50"
              value={value} 
              onChange={(e) => setValue(e.target.value)} 
              placeholder="0.0"
            />
          </div>
          <div className="space-y-2">
            <label className="text-sm font-medium leading-none">Unit</label>
            <input 
              type="text" 
              className="flex h-10 w-full rounded-md border border-input bg-background px-3 py-2 text-sm ring-offset-background file:border-0 file:bg-transparent file:text-sm file:font-medium placeholder:text-muted-foreground focus-visible:outline-none focus-visible:ring-2 focus-visible:ring-ring focus-visible:ring-offset-2 disabled:cursor-not-allowed disabled:opacity-50"
              value={unit} 
              readOnly
            />
          </div>
        </div>

        <button 
          type="submit" 
          disabled={loading}
          className="inline-flex items-center justify-center rounded-md text-sm font-medium ring-offset-background transition-colors focus-visible:outline-none focus-visible:ring-2 focus-visible:ring-ring focus-visible:ring-offset-2 disabled:pointer-events-none disabled:opacity-50 bg-primary text-primary-foreground hover:bg-primary/90 h-10 px-4 py-2 w-full"
        >
          {loading ? 'Recording...' : 'Record Vital Sign'}
        </button>

        {error && (
          <div className="flex items-center gap-2 p-3 text-sm text-destructive bg-destructive/10 rounded-md border border-destructive/20">
            <AlertCircle className="h-4 w-4" />
            <span>{error}</span>
          </div>
        )}

        {success && (
          <div className="flex items-center gap-2 p-3 text-sm text-green-600 bg-green-50 rounded-md border border-green-200">
            <CheckCircle2 className="h-4 w-4" />
            <span>Successfully recorded!</span>
          </div>
        )}
      </form>
    </div>
  );
};

export default VitalSignForm;
