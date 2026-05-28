export const vitalSignService = {
    async recordVital(patientId, dto) {
        const response = await fetch(`/patients/${patientId}/vitals`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(dto)
        });
        if (!response.ok) {
            const errorText = await response.text();
            throw new Error(errorText || 'Failed to record vital sign');
        }
        return response;
    },

    async getVitals(patientId, params) {
        let url = `/patients/${patientId}/vitals`;
        if (params) {
            const query = new URLSearchParams(params).toString();
            url += `?${query}`;
        }
        const response = await fetch(url);
        return response.json();
    },

    async getAlerts(patientId) {
        const response = await fetch(`/patients/${patientId}/alerts`);
        if (!response.ok) return [];
        return response.json();
    }
};
