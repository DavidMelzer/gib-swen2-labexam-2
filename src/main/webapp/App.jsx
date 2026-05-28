import React, { useState } from 'react';
import VitalSignForm from './components/VitalSignForm';
import VitalsTable from './components/VitalsTable';
import AlertPanel from './components/AlertPanel';
import ErrorBoundary from './components/ErrorBoundary';
import { Users, Heart } from 'lucide-react';
import './css/App.css';

function App() {
  const [patientId, setPatientId] = useState(1);
  const [refreshKey, setRefreshKey] = useState(0);

  const handleVitalRecorded = () => {
    setRefreshKey(prev => prev + 1);
  };

  return (
    <div className="min-h-screen bg-background text-foreground">
      <header className="sticky top-0 z-50 w-full border-b bg-background/95 backdrop-blur supports-[backdrop-filter]:bg-background/60">
        <div className="container flex h-16 items-center justify-between px-8">
          <div className="flex items-center gap-2">
            <Heart className="h-6 w-6 text-primary fill-primary" />
            <span className="text-xl font-bold">VitalWatch Pro</span>
          </div>
          
          <div className="flex items-center gap-4 bg-muted/50 px-4 py-1.5 rounded-full border">
            <Users className="h-4 w-4 text-muted-foreground" />
            <div className="flex items-center gap-2">
              <span className="text-sm font-medium text-muted-foreground">Patient:</span>
              <input 
                type="number" 
                className="w-12 bg-transparent text-sm font-bold focus:outline-none border-b border-primary/30 text-center"
                value={patientId} 
                onChange={(e) => setPatientId(parseInt(e.target.value) || 1)} 
              />
            </div>
          </div>
        </div>
      </header>
      
      <main className="container mx-auto p-8 max-w-7xl">
        <div className="grid grid-cols-1 lg:grid-cols-12 gap-8">
          {/* Left Column: Form and Alerts */}
          <div className="lg:col-span-4 space-y-8">
            <ErrorBoundary>
              <VitalSignForm patientId={patientId} onVitalRecorded={handleVitalRecorded} />
            </ErrorBoundary>
            
            <ErrorBoundary>
              <AlertPanel patientId={patientId} />
            </ErrorBoundary>
          </div>

          {/* Right Column: History */}
          <div className="lg:col-span-8">
            <div className="flex items-center gap-2 mb-4">
              <h2 className="text-2xl font-bold tracking-tight">Vitals History</h2>
            </div>
            <ErrorBoundary>
              <VitalsTable key={`${patientId}-${refreshKey}`} patientId={patientId} />
            </ErrorBoundary>
          </div>
        </div>
      </main>

      <footer className="border-t py-6 mt-12">
        <div className="container px-8 flex justify-between items-center text-sm text-muted-foreground">
          <p>© 2026 ClinicPlus VitalWatch Modul</p>
          <p>Version 2.0.0-PRO</p>
        </div>
      </footer>
    </div>
  );
}

export default App;
