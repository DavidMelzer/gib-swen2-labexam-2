import React, { useState, useEffect } from 'react';
import { vitalSignService } from '../services/vitalSignService';
import { Bell, AlertTriangle, AlertCircle, Info } from 'lucide-react';
import { clsx } from 'clsx';
import { twMerge } from 'tailwind-merge';

function cn(...inputs) {
  return twMerge(clsx(inputs));
}

const AlertPanel = ({ patientId }) => {
  const [alerts, setAlerts] = useState([]);

  useEffect(() => {
    const loadAlerts = async () => {
      try {
        const data = await vitalSignService.getAlerts(patientId);
        setAlerts(data);
      } catch (error) {
        console.error("Failed to load alerts", error);
      }
    };

    loadAlerts();
    const interval = setInterval(loadAlerts, 5000); // Auto-refresh every 5s
    return () => clearInterval(interval);
  }, [patientId]);

  const getSeverityIcon = (severity) => {
    switch (severity) {
      case 'CRITICAL': return <AlertCircle className="h-5 w-5" />;
      case 'WARNING': return <AlertTriangle className="h-5 w-5" />;
      default: return <Info className="h-5 w-5" />;
    }
  };

  return (
    <div className="bg-card text-card-foreground rounded-lg border shadow-sm p-6">
      <div className="flex items-center gap-2 mb-4">
        <Bell className="h-5 w-5 text-primary" />
        <h3 className="text-lg font-semibold">Active Alerts</h3>
      </div>

      <div className="space-y-3">
        {alerts.length === 0 ? (
          <p className="text-sm text-muted-foreground italic text-center py-4">
            No active alerts.
          </p>
        ) : (
          alerts.map((alert) => (
            <div 
              key={alert.id} 
              className={cn(
                "flex items-start gap-3 p-4 rounded-md border text-sm",
                alert.severity === 'CRITICAL' && "bg-destructive/10 border-destructive/20 text-destructive",
                alert.severity === 'WARNING' && "bg-amber-50 border-amber-200 text-amber-700",
                alert.severity === 'INFO' && "bg-blue-50 border-blue-200 text-blue-700"
              )}
            >
              <div className="shrink-0 mt-0.5">
                {getSeverityIcon(alert.severity)}
              </div>
              <div className="flex-1">
                <p className="font-semibold leading-none mb-1">{alert.severity}</p>
                <p className="text-sm opacity-90">{alert.message}</p>
                <p className="text-xs mt-2 opacity-70">
                  {new Date(alert.createdAt).toLocaleString()}
                </p>
              </div>
            </div>
          ))
        )}
      </div>
    </div>
  );
};

export default AlertPanel;
