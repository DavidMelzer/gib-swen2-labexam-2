import { useState, useEffect } from 'react';
import { vitalSignService } from '../services/vitalSignService';

export const useVitalSigns = (patientId) => {
    const [vitals, setVitals] = useState([]);
    const [loading, setLoading] = useState(false);
    const [error, setError] = useState(null);

    const refresh = async (params) => {
        setLoading(true);
        try {
            const data = await vitalSignService.getVitals(patientId, params);
            setVitals(data);
        } catch (e) {
            setError(e.message);
        } finally {
            setLoading(false);
        }
    };

    useEffect(() => {
        refresh();
    }, [patientId]);

    return { vitals, loading, error, refresh };
};
