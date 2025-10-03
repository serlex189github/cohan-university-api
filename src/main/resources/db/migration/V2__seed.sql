-- V2__seed.sql
INSERT INTO address (street, city, state, postal_code, country) VALUES
('Calle 10 # 20-30', 'Medellín', 'Antioquia', '050021', 'Colombia'),
('Carrera 7 # 72-41', 'Bogotá', 'Cundinamarca', '110111', 'Colombia');

INSERT INTO person (document_id, name, phone_number, email_address, address_id) VALUES
('CC1001', 'Juan Pérez', '3001234567', 'juan.perez@cohan.edu.co', 1),
('CC1002', 'María Gómez', '3107654321', 'maria.gomez@cohan.edu.co', 2);

INSERT INTO student (id, student_number, average_mark) VALUES
(1, 'STU-001', 4.20);

INSERT INTO professor (id, professor_number, salary) VALUES
(2, 'PROF-001', 9500000.00);