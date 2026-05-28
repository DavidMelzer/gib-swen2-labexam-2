-- Patients
INSERT INTO Patient (id, name) VALUES (1, 'Max Mustermann');
INSERT INTO Patient (id, name) VALUES (2, 'Erika Musterfrau');
INSERT INTO Patient (id, name) VALUES (3, 'John Doe');
INSERT INTO Patient (id, name) VALUES (4, 'Jane Smith');
INSERT INTO Patient (id, name) VALUES (5, 'Patient Zero');

-- Alert Thresholds
INSERT INTO AlertThreshold (id, vitalType, minValue, maxValue, unit) VALUES (1, 'HR', 60.0, 100.0, 'bpm');
INSERT INTO AlertThreshold (id, vitalType, minValue, maxValue, unit) VALUES (2, 'BP', 90.0, 140.0, 'mmHg');
INSERT INTO AlertThreshold (id, vitalType, minValue, maxValue, unit) VALUES (3, 'O2SAT', 95.0, 100.0, '%');
INSERT INTO AlertThreshold (id, vitalType, minValue, maxValue, unit) VALUES (4, 'TEMP', 36.0, 37.5, '°C');

-- Initial Vital Signs for Patient 1
INSERT INTO VitalSign (id, patient_id, type, measured_value, unit, timestamp) VALUES (1, 1, 'HR', 75.0, 'bpm', CURRENT_TIMESTAMP);
INSERT INTO VitalSign (id, patient_id, type, measured_value, unit, timestamp) VALUES (2, 1, 'TEMP', 36.8, '°C', CURRENT_TIMESTAMP);

ALTER SEQUENCE Patient_SEQ RESTART WITH 6;
ALTER SEQUENCE AlertThreshold_SEQ RESTART WITH 5;
ALTER SEQUENCE VitalSign_SEQ RESTART WITH 3;
ALTER SEQUENCE Alert_SEQ RESTART WITH 1;
