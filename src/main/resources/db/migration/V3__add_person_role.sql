-- V3__add_person_role.sql
ALTER TABLE person
  ADD COLUMN role VARCHAR(4) NULL AFTER email_address;

-- Backfill desde tablas hijas (JOINED: PK=FK)
UPDATE person p
JOIN student s   ON s.id = p.id
SET p.role = 'STUD';

UPDATE person p
JOIN professor pr ON pr.id = p.id
SET p.role = 'PROF';

-- Default para cualquier Person “pura”
UPDATE person p
SET p.role = 'STUD'
WHERE p.role IS NULL;

-- Endurecer, constraint y índice
ALTER TABLE person
  MODIFY COLUMN role VARCHAR(4) NOT NULL,
  ADD CONSTRAINT chk_person_role CHECK (role IN ('STUD','PROF','PEND')),
  ADD INDEX idx_person_role (role);