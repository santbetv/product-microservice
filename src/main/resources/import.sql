-- 1) Seller
INSERT INTO sellers (name, reputation, registration_date)
VALUES ('TecnoShop', 4.7, DATE '2018-05-10');

-- 2) Item (coincide con columnas reales que crea Hibernate)
INSERT INTO items (title, description,
                   currency, amount, decimals,
                   mode, free_shipping, estimated_delivery,
                   available, sold_quantity,
                   average_rating, total_reviews,
                   seller_id)
VALUES ('Smartphone XYZ',
        'Pantalla 6.5", 128 GB, camara 48 MP',
        'ARS', 49999.00, 0,
        'full', TRUE, '3-5 dias habiles',
        12, 250,
        4.3, 124,
        (SELECT id FROM sellers WHERE name = 'TecnoShop'));

-- 3) Imágenes
INSERT INTO item_pictures (item_id, url)
VALUES ((SELECT id FROM items WHERE title = 'Smartphone XYZ'), 'https://example.com/smartphone1.jpg'),
       ((SELECT id FROM items WHERE title = 'Smartphone XYZ'), 'https://example.com/smartphone2.jpg'),
       ((SELECT id FROM items WHERE title = 'Smartphone XYZ'), 'https://example.com/smartphone3.jpg');

-- 4) Atributos (ojo: la columna se llama attribute_value)
INSERT INTO item_attributes (item_id, name, attribute_value)
VALUES ((SELECT id FROM items WHERE title = 'Smartphone XYZ'), 'Marca', 'Samsung'),
       ((SELECT id FROM items WHERE title = 'Smartphone XYZ'), 'Modelo', 'Galaxy XYZ'),
       ((SELECT id FROM items WHERE title = 'Smartphone XYZ'), 'Color', 'Negro'),
       ((SELECT id FROM items WHERE title = 'Smartphone XYZ'), 'Almacenamiento', '128GB'),
       ((SELECT id FROM items WHERE title = 'Smartphone XYZ'), 'RAM', '8GB');

-- 5) Categorías
INSERT INTO item_categories (item_id, category)
VALUES ((SELECT id FROM items WHERE title = 'Smartphone XYZ'), 'Electronicos'),
       ((SELECT id FROM items WHERE title = 'Smartphone XYZ'), 'Celulares y Smartphones'),
       ((SELECT id FROM items WHERE title = 'Smartphone XYZ'), 'Samsung');

-- 6) Comentarios destacados
INSERT INTO item_top_comments (item_id, comment)
VALUES ((SELECT id FROM items WHERE title = 'Smartphone XYZ'), 'Excelente calidad de camara'),
       ((SELECT id FROM items WHERE title = 'Smartphone XYZ'), 'Bateria dura todo el dia'),
       ((SELECT id FROM items WHERE title = 'Smartphone XYZ'), 'Muy buena relacion precio-calidad');
