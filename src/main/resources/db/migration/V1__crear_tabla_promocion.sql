CREATE TABLE promocion (
    id BIGSERIAL PRIMARY KEY,
    comercio VARCHAR(150) NOT NULL,
    direccion VARCHAR(200) NOT NULL,
    latitud DOUBLE PRECISION NOT NULL,
    longitud DOUBLE PRECISION NOT NULL,
    consumo_promedio_por_persona NUMERIC(10,2) NOT NULL,
    dia_semana VARCHAR(20) NOT NULL,
    hora_inicio TIME NOT NULL,
    hora_fin TIME NOT NULL,
    porcentaje_descuento NUMERIC(5,2) NOT NULL,
    activa BOOLEAN NOT NULL DEFAULT TRUE
);
