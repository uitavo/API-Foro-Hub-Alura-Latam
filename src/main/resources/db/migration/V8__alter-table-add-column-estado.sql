ALTER TABLE topicos ADD COLUMN estado TINYINT(1) DEFAULT 1 NOT NULL COMMENT 'Estado del tópico: 1=activo, 0=inactivo';
