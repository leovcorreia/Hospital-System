INSERT INTO hospitals (id, name, phone, cnpj, ward_quantity) VALUES (1, 'Hospital São Lucas', '44999998888', '12345678000199', 2);

INSERT INTO wards (id, specialty, room_quantity, hospital_id) VALUES (1, 'Cardiology', 2, 1);
INSERT INTO wards (id, specialty, room_quantity, hospital_id) VALUES (2, 'Pediatrics', 2, 1);

INSERT INTO rooms (id, room_code, status, bed_quantity, ward_id) VALUES (1, 'CARD-1', 'AVAILABLE', 2, 1);
INSERT INTO rooms (id, room_code, status, bed_quantity, ward_id) VALUES (2, 'CARD-2', 'AVAILABLE', 2, 1);
INSERT INTO rooms (id, room_code, status, bed_quantity, ward_id) VALUES (3, 'PEDI-1', 'AVAILABLE', 2, 2);
INSERT INTO rooms (id, room_code, status, bed_quantity, ward_id) VALUES (4, 'PEDI-2', 'AVAILABLE', 2, 2);

INSERT INTO beds (id, bed_number, status, room_id) VALUES (1, 1, 'UNOCCUPIED', 1);
INSERT INTO beds (id, bed_number, status, room_id) VALUES (2, 2, 'OCCUPIED', 1);
INSERT INTO beds (id, bed_number, status, room_id) VALUES (3, 1, 'UNOCCUPIED', 2);
INSERT INTO beds (id, bed_number, status, room_id) VALUES (4, 2, 'IN_PREPARATION', 2);
INSERT INTO beds (id, bed_number, status, room_id) VALUES (5, 1, 'OCCUPIED', 3);
INSERT INTO beds (id, bed_number, status, room_id) VALUES (6, 2, 'UNOCCUPIED', 3);
INSERT INTO beds (id, bed_number, status, room_id) VALUES (7, 1, 'UNOCCUPIED', 4);
INSERT INTO beds (id, bed_number, status, room_id) VALUES (8, 2, 'UNOCCUPIED', 4);

INSERT INTO patients (id, name, phone, cpf) VALUES (1, 'João Silva', '44911112222', '12345678901');
INSERT INTO patients (id, name, phone, cpf) VALUES (2, 'Maria Oliveira', '44933334444', '98765432100');
INSERT INTO patients (id, name, phone, cpf) VALUES (3, 'Carlos Souza', '44955556666', '45678912300');

INSERT INTO admission_log (id, bed_id, patient_id, admission_date, admission_status)
VALUES (1, 2, 1, '2026-03-18 10:00:00', 'ADMISSION');

INSERT INTO admission_log (id, bed_id, patient_id, admission_date, admission_status)
VALUES (2, 5, 2, '2026-03-18 11:30:00', 'ADMISSION');

INSERT INTO admission_log (id, bed_id, patient_id, admission_date, admission_status)
VALUES (3, 5, 2, '2026-03-19 09:00:00', 'DISCHARGE');