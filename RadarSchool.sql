-- system chcp 65001;

SET NAMES 'utf8mb4';
SET CHARACTER SET utf8mb4;

CREATE DATABASE radarschool
CHARACTER SET utf8mb4
COLLATE utf8mb4_unicode_ci;

USE radarschool;

CREATE TABLE users (
    id INT UNSIGNED NOT NULL AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    lastname VARCHAR(100) NOT NULL,
    username VARCHAR(100) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    email VARCHAR(150) UNIQUE,
    phone VARCHAR(30) UNIQUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (id)
)
ENGINE=InnoDB
DEFAULT CHARSET=utf8mb4
COLLATE=utf8mb4_unicode_ci;

CREATE TABLE teachers (
    id INT UNSIGNED NOT NULL AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    lastname VARCHAR(100) NOT NULL,
    email VARCHAR(150) UNIQUE,
    phone VARCHAR(15) UNIQUE,
    department VARCHAR(100),
    title VARCHAR(50), -- Ej: "Mtro.", "Dr.", "Ing."
    hire_date DATE DEFAULT CURRENT_DATE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (id)
)
ENGINE=InnoDB
DEFAULT CHARSET=utf8mb4;

CREATE TABLE students (
    id INT UNSIGNED NOT NULL AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    lastname VARCHAR(100) NOT NULL,
    email VARCHAR(150) UNIQUE,
    phone VARCHAR(15) UNIQUE,
    enrollment_number VARCHAR(50) UNIQUE NOT NULL,
    admission_date DATE DEFAULT CURRENT_DATE,
    status ENUM('Activo', 'Baja', 'Egresado') DEFAULT 'Activo',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (id)
)
ENGINE=InnoDB
DEFAULT CHARSET=utf8mb4;

CREATE TABLE careers (
    id INT UNSIGNED NOT NULL AUTO_INCREMENT,
    name VARCHAR(150) NOT NULL,
    description TEXT,
    duration_semester INT DEFAULT 6,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (id)
)
ENGINE=InnoDB
DEFAULT CHARSET=utf8mb4;

CREATE TABLE groups (
    id INT UNSIGNED NOT NULL AUTO_INCREMENT,
    name VARCHAR(50) NOT NULL,
    career_id INT UNSIGNED NOT NULL,
    semester INT NOT NULL,
    shift ENUM('Matutino', 'Vespertino', 'Nocturno') DEFAULT 'Matutino',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    CONSTRAINT fk_groups_career
        FOREIGN KEY (career_id) REFERENCES careers(id)
        ON DELETE CASCADE
)
ENGINE=InnoDB
DEFAULT CHARSET=utf8mb4;

CREATE TABLE subjects (
    id INT UNSIGNED NOT NULL AUTO_INCREMENT,
    name VARCHAR(150) NOT NULL,
    career_id INT UNSIGNED NOT NULL,
    -- teacher_id INT UNSIGNED DEFAULT NULL,
    credits INT DEFAULT 5,
    description TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    CONSTRAINT fk_subjects_career
        FOREIGN KEY (career_id) REFERENCES careers(id)
        ON DELETE CASCADE,
    -- CONSTRAINT fk_subjects_teacher
    --    FOREIGN KEY (teacher_id) REFERENCES teachers(id)
    --    ON DELETE SET NULL
)
ENGINE=InnoDB
DEFAULT CHARSET=utf8mb4;

ALTER TABLE students
ADD COLUMN group_id INT UNSIGNED,
ADD CONSTRAINT fk_students_group
    FOREIGN KEY (group_id) REFERENCES groups(id)
    ON DELETE SET NULL;

INSERT INTO users (name, lastname, username, password_hash, email, phone)
VALUES
('Joe', 'Doe', 'Root', 'pass', 'joe.doe@example.com', '5527656963');

INSERT INTO teachers (name, lastname, email, phone, department, title)
VALUES
('Rosa', 'García', 'rgarcia@uni.mx', '555111001', 'Ciencias Computacionales', 'Mtra.'),
('Carlos', 'Pérez', 'cperez@uni.mx', '555111002', 'Matemáticas', 'Dr.'),
('Elena', 'Santos', 'esantos@uni.mx', '555111003', 'Física', 'Ing.');

INSERT INTO careers (name, description, duration_semester)
VALUES
('Ingeniería en Sistemas Computacionales', 'Carrera enfocada en desarrollo de software y redes.', 9),
('Licenciatura en Matemáticas', 'Formación matemática avanzada con enfoque en análisis y estadística.', 4),
('Ingeniería Industrial', 'Carrera orientada a la optimización de procesos y gestión empresarial.', 4);

INSERT INTO groups (name, career_id, semester, shift)
VALUES
('IS-101', 1, 1, 'Matutino'),
('MAT-201', 2, 2, 'Vespertino'),
('IND-301', 3, 3, 'Matutino');

-- INSERT INTO subjects (name, career_id, teacher_id, credits, description)
-- VALUES
-- ('Programación I', 1, 1, 6, 'Introducción a la programación estructurada.'),
-- ('Álgebra Lineal', 2, 2, 5, 'Matrices, vectores y transformaciones lineales.'),
-- ('Gestión de Producción', 3, 3, 4, 'Principios de administración de la producción industrial.');

INSERT INTO subjects (name, career_id, credits, description)
VALUES
('Programación I', 1, 6, 'Introducción a la programación estructurada.'),
('Álgebra Lineal', 2, 5, 'Matrices, vectores y transformaciones lineales.'),
('Gestión de Producción', 3, 4, 'Principios de administración de la producción industrial.');

INSERT INTO students (name, lastname, email, phone, enrollment_number, group_id, status)
VALUES
('Luis', 'Martínez', 'lmartinez@alumnos.uni.mx', '555222001', 'A001', 1, 'Activo'),
('Daniela', 'Reyes', 'dreyes@alumnos.uni.mx', '555222002', 'A002', 2, 'Activo'),
('Jorge', 'Serrano', 'jserrano@alumnos.uni.mx', '555222003', 'A003', 3, 'Activo');
