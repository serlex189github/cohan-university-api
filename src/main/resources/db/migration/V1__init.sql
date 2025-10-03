-- V1__init.sql
-- Schema creation
-- ADDRESS primero (puede existir sin person)
CREATE TABLE IF NOT EXISTS address (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    street VARCHAR(100) NOT NULL,
    city VARCHAR(50) NOT NULL,
    state VARCHAR(50),
    postal_code VARCHAR(20),
    country VARCHAR(50)
) ENGINE=InnoDB;

-- PERSON (tiene exactamente 1 address)
CREATE TABLE IF NOT EXISTS person (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    document_id VARCHAR(20) NOT NULL,
    name VARCHAR(100) NOT NULL,
    phone_number VARCHAR(20),
    email_address VARCHAR(100),
    address_id BIGINT NOT NULL,
    CONSTRAINT uk_person_document_id UNIQUE (document_id),
    CONSTRAINT uk_person_address UNIQUE (address_id),
    CONSTRAINT fk_person_address FOREIGN KEY (address_id)
        REFERENCES address(id)
        ON DELETE RESTRICT
        ON UPDATE CASCADE
) ENGINE=InnoDB;

-- STUDENT (JOINED)
CREATE TABLE IF NOT EXISTS student (
    id BIGINT PRIMARY KEY,
    student_number VARCHAR(20) NOT NULL,
    average_mark DECIMAL(5,2),
    CONSTRAINT uk_student_number UNIQUE (student_number),
    CONSTRAINT fk_student_person FOREIGN KEY (id) REFERENCES person(id) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB;

-- PROFESSOR (JOINED)
CREATE TABLE IF NOT EXISTS professor (
    id BIGINT PRIMARY KEY,
    professor_number VARCHAR(20) NOT NULL,
    salary DECIMAL(10,2) NOT NULL,
    CONSTRAINT uk_professor_number UNIQUE (professor_number),
    CONSTRAINT fk_professor_person FOREIGN KEY (id) REFERENCES person(id) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB;
