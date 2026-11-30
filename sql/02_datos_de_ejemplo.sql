USE inventario_db;

INSERT INTO categoria (nombre, descripcion) VALUES
('Periféricos', 'Teclados, mouse y accesorios de computación'),
('Software', 'Licencias y productos digitales'),
('Oficina', 'Artículos de escritorio y papelería'),
('Sin productos', 'Categoría de ejemplo para probar la eliminación');

INSERT INTO producto (nombre, precio, stock, tipo, id_categoria) VALUES
('Teclado mecánico', 34990.00, 15, 'FISICO', 1),
('Mouse inalámbrico', 12990.00, 30, 'FISICO', 1),
('Licencia antivirus 1 año', 19990.00, 100, 'DIGITAL', 2),
('Curso online de Python', 24990.00, 50, 'DIGITAL', 2),
('Resma de papel carta', 4990.00, 80, 'FISICO', 3);
