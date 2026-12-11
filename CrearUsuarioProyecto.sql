USE master;
GO

-- Crear el login de SQL Server si todavía no existe
IF NOT EXISTS (
    SELECT 1
    FROM sys.server_principals
    WHERE name = 'proyecto_app'
)
BEGIN
    CREATE LOGIN proyecto_app
    WITH PASSWORD = 'ProyectoApp123!';
END
GO

USE ProyectoFinalCitas;
GO

-- Crear el usuario dentro de la base de datos si todavía no existe
IF NOT EXISTS (
    SELECT 1
    FROM sys.database_principals
    WHERE name = 'proyecto_app'
)
BEGIN
    CREATE USER proyecto_app
    FOR LOGIN proyecto_app;
END
GO

-- Permiso de lectura
IF IS_ROLEMEMBER('db_datareader', 'proyecto_app') <> 1
BEGIN
    ALTER ROLE db_datareader
    ADD MEMBER proyecto_app;
END
GO

-- Permiso de escritura
IF IS_ROLEMEMBER('db_datawriter', 'proyecto_app') <> 1
BEGIN
    ALTER ROLE db_datawriter
    ADD MEMBER proyecto_app;
END
GO