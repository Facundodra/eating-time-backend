CREATE TABLE IF NOT EXISTS platos (
    id SERIAL PRIMARY KEY,
    titulo VARCHAR(100) NOT NULL,
    descripcion TEXT,
    precio NUMERIC(10,2) NOT NULL,
    foto TEXT
);

INSERT INTO platos (titulo, descripcion, precio, foto) VALUES
('Milanesa con papas', 'Milanesa de carne con papas fritas', 350.00, 'https://ejemplo.com/milanesa.jpg'),
('Hamburguesa completa', 'Hamburguesa con queso, lechuga y tomate', 420.00, 'https://ejemplo.com/hamburguesa.jpg'),
('Pizza muzzarella', 'Pizza clasica de muzzarella', 500.00, 'https://ejemplo.com/pizza.jpg');