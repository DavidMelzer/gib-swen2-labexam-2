import React, { useState, useEffect, useCallback } from 'react';
import { vitalSignService } from '../services/vitalSignService';
import { RefreshCw, Filter } from 'lucide-react';

const VitalsTable = ({ patientId }) => {
  const [vitals, setVitals] = useState([]);
  const [loading, setLoading] = useState(false);
  const [typeFilter, setTypeFilter] = useState('');

  const loadVitals = useCallback(async () => {
    setLoading(true);
    try {
      const params = typeFilter ? { type: typeFilter } : {};
      const data = await vitalSignService.getVitals(patientId, params);
      setVitals(data);
    } catch (error) {
      console.error("Failed to load vitals", error);
    } finally {
      setLoading(false);
    }
  }, [patientId, typeFilter]);

  useEffect(() => {
    loadVitals();
  }, [loadVitals]);

  return (
    <div className="bg-card text-card-foreground rounded-lg border shadow-sm overflow-hidden">
      <div className="p-6 border-b flex items-center justify-between gap-4">
        <div className="flex items-center gap-2">
          <Filter className="h-4 w-4 text-muted-foreground" />
          <select 
            className="bg-transparent text-sm font-medium focus:outline-none"
            value={typeFilter}
            onChange={(e) => setTypeFilter(e.target.value)}
          >
            <option value="">All Types</option>
            <option value="HR">Heart Rate</option>
            <option value="BP">Blood Pressure</option>
            <option value="O2SAT">O2 Saturation</option>
            <option value="TEMP">Temperature</option>
          </select>
        </div>
        
        <button 
          onClick={loadVitals}
          disabled={loading}
          className="inline-flex items-center justify-center rounded-md text-sm font-medium transition-colors hover:bg-accent hover:text-accent-foreground h-8 w-8"
        >
          <RefreshCw className={`h-4 w-4 ${loading ? 'animate-spin' : ''}`} />
        </button>
      </div>

      <div className="relative w-full overflow-auto">
        <table className="w-full caption-bottom text-sm">
          <thead className="[&_tr]:border-b">
            <tr className="border-b transition-colors hover:bg-muted/50 data-[state=selected]:bg-muted">
              <th className="h-12 px-4 text-left align-middle font-medium text-muted-foreground">Type</th>
              <th className="h-12 px-4 text-left align-middle font-medium text-muted-foreground">Value</th>
              <th className="h-12 px-4 text-left align-middle font-medium text-muted-foreground">Unit</th>
              <th className="h-12 px-4 text-left align-middle font-medium text-muted-foreground">Timestamp</th>
            </tr>
          </thead>
          <tbody className="[&_tr:last-child]:border-0">
            {vitals.length === 0 ? (
              <tr>
                <td colSpan="4" className="p-8 text-center text-muted-foreground">
                  No records found.
                </td>
              </tr>
            ) : (
              vitals.map((v) => (
                <tr key={v.id} className="border-b transition-colors hover:bg-muted/50">
                  <td className="p-4 align-middle font-medium">{v.type}</td>
                  <td className="p-4 align-middle">{v.value}</td>
                  <td className="p-4 align-middle text-muted-foreground">{v.unit}</td>
                  <td className="p-4 align-middle text-muted-foreground">
                    {new Date(v.timestamp).toLocaleString()}
                  </td>
                </tr>
              ))
            )}
          </tbody>
        </table>
      </div>
    </div>
  );
};

export default VitalsTable;
