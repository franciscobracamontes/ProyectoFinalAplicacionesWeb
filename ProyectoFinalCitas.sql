CREATE DATABASE ProyectoFinalCitas;
GO

USE ProyectoFinalCitas;
GO


CREATE TABLE usuarios (
    id_usuario INT IDENTITY(1,1) PRIMARY KEY,
    usuario NVARCHAR(50) NOT NULL UNIQUE,
    password_hash VARCHAR(128) NOT NULL,
    nombre NVARCHAR(100) NOT NULL,
    rol NVARCHAR(30) NOT NULL DEFAULT 'ADMIN',
    activo BIT NOT NULL DEFAULT 1
);
GO


CREATE TABLE pacientes (
    id_paciente INT IDENTITY(1,1) PRIMARY KEY,
    nombre NVARCHAR(80) NOT NULL,
    apellido NVARCHAR(80) NOT NULL,
    telefono NVARCHAR(20),
    correo NVARCHAR(120),
    fecha_nacimiento DATE,
    activo BIT NOT NULL DEFAULT 1,
    fecha_registro DATETIME2 NOT NULL DEFAULT GETDATE()
);
GO


CREATE TABLE medicos (
    id_medico INT IDENTITY(1,1) PRIMARY KEY,
    nombre NVARCHAR(80) NOT NULL,
    apellido NVARCHAR(80) NOT NULL,
    telefono NVARCHAR(20),
    correo NVARCHAR(120),
    cedula_profesional NVARCHAR(30),
    activo BIT NOT NULL DEFAULT 1
);
GO


CREATE TABLE especialidades (
    id_especialidad INT IDENTITY(1,1) PRIMARY KEY,
    nombre NVARCHAR(100) NOT NULL,
    descripcion NVARCHAR(250),
    activo BIT NOT NULL DEFAULT 1
);
GO


CREATE TABLE medico_especialidad (
    id_medico INT NOT NULL,
    id_especialidad INT NOT NULL,

    PRIMARY KEY (id_medico, id_especialidad),

    CONSTRAINT FK_medico_especialidad_medico
        FOREIGN KEY (id_medico)
        REFERENCES medicos(id_medico),

    CONSTRAINT FK_medico_especialidad_especialidad
        FOREIGN KEY (id_especialidad)
        REFERENCES especialidades(id_especialidad)
);
GO


CREATE TABLE citas (
    id_cita INT IDENTITY(1,1) PRIMARY KEY,
    id_paciente INT NOT NULL,
    id_medico INT NOT NULL,
    fecha DATE NOT NULL,
    hora TIME(0) NOT NULL,
    motivo NVARCHAR(250) NOT NULL,
    estado NVARCHAR(20) NOT NULL DEFAULT 'PENDIENTE',
    fecha_registro DATETIME2 NOT NULL DEFAULT GETDATE(),

    CONSTRAINT FK_citas_paciente
        FOREIGN KEY (id_paciente)
        REFERENCES pacientes(id_paciente),

    CONSTRAINT FK_citas_medico
        FOREIGN KEY (id_medico)
        REFERENCES medicos(id_medico),

    CONSTRAINT CK_citas_estado
        CHECK (
            estado IN (
                'PENDIENTE',
                'CONFIRMADA',
                'ATENDIDA',
                'CANCELADA'
            )
        )
);
GO


-- Usuario administrador
-- Usuario: admin
-- Contraseña: admin123

INSERT INTO usuarios (
    usuario,
    password_hash,
    nombre,
    rol
)
VALUES (
    'admin',
    CONVERT(
        VARCHAR(128),
        HASHBYTES('SHA2_512', 'admin123'),
        2
    ),
    'Administrador',
    'ADMIN'
);
GO


-- Especialidades iniciales

INSERT INTO especialidades (
    nombre,
    descripcion
)
VALUES
(
    'Medicina General',
    'Consulta médica general'
),
(
    'Pediatría',
    'Atención médica infantil'
),
(
    'Cardiología',
    'Atención cardiovascular'
);
GO


-- Médicos iniciales

INSERT INTO medicos (
    nombre,
    apellido,
    telefono,
    correo,
    cedula_profesional
)
VALUES
(
    'Ana',
    'López',
    '6441234567',
    'ana.lopez@clinica.com',
    'MED001'
),
(
    'Carlos',
    'Ramírez',
    '6447654321',
    'carlos.ramirez@clinica.com',
    'MED002'
);
GO


-- Relación médicos - especialidades

INSERT INTO medico_especialidad (
    id_medico,
    id_especialidad
)
VALUES
(1, 1),
(2, 3);
GO