-- Données d'initialisation pour les artistes
INSERT INTO artists (name, genre, description, followers, revenue, active, created_at, updated_at) VALUES
('Taylor Swift', 'Pop', 'Chanteuse pop américaine avec une audience mondiale massive', 250000000, 1500000.0, true, NOW(), NOW()),
('Drake', 'Hip-Hop', 'Rappeur canadien, l''un des artistes les plus streamés au monde', 180000000, 1200000.0, true, NOW(), NOW()),
('Billie Eilish', 'Alternative Pop', 'Chanteuse alternative pop avec une esthétique unique', 120000000, 800000.0, true, NOW(), NOW()),
('The Weeknd', 'R&B', 'Chanteur R&B canadien avec un style sombre et mélancolique', 90000000, 600000.0, true, NOW(), NOW()),
('Ariana Grande', 'Pop', 'Chanteuse pop avec une voix puissante et une grande audience', 200000000, 1000000.0, true, NOW(), NOW()),
('Ed Sheeran', 'Folk Pop', 'Auteur-compositeur-interprète britannique', 150000000, 900000.0, true, NOW(), NOW()),
('Dua Lipa', 'Pop', 'Chanteuse pop britannique avec des hits internationaux', 80000000, 500000.0, true, NOW(), NOW()),
('Post Malone', 'Hip-Hop', 'Rappeur américain avec un style unique', 70000000, 400000.0, true, NOW(), NOW()),
('Olivia Rodrigo', 'Pop Rock', 'Chanteuse pop rock émergente', 60000000, 300000.0, true, NOW(), NOW()),
('Bad Bunny', 'Reggaeton', 'Chanteur reggaeton portoricain', 100000000, 700000.0, true, NOW(), NOW());

-- Données d'initialisation pour les marques
INSERT INTO brands (name, category, description, budget, campaigns, rating, active, created_at, updated_at) VALUES
('Nike', 'Sport', 'Marque de sport leader mondial, spécialisée dans les équipements sportifs', 5000000.0, 150, 4.8, true, NOW(), NOW()),
('Adidas', 'Sport', 'Marque de sport allemande, concurrente directe de Nike', 4000000.0, 120, 4.6, true, NOW(), NOW()),
('Apple', 'Technologie', 'Entreprise technologique américaine, créatrice de l''iPhone', 8000000.0, 200, 4.9, true, NOW(), NOW()),
('Samsung', 'Technologie', 'Conglomérat sud-coréen, leader en électronique', 6000000.0, 180, 4.5, true, NOW(), NOW()),
('Coca-Cola', 'Boissons', 'Marque de boissons gazeuses la plus connue au monde', 7000000.0, 250, 4.7, true, NOW(), NOW()),
('Pepsi', 'Boissons', 'Concurrente directe de Coca-Cola', 5000000.0, 200, 4.4, true, NOW(), NOW()),
('McDonald''s', 'Restauration', 'Chaîne de restauration rapide mondiale', 4000000.0, 300, 4.2, true, NOW(), NOW()),
('Starbucks', 'Restauration', 'Chaîne de cafés américaine', 3000000.0, 150, 4.3, true, NOW(), NOW()),
('Spotify', 'Musique', 'Plateforme de streaming musical', 2000000.0, 100, 4.6, true, NOW(), NOW()),
('YouTube Music', 'Musique', 'Service de streaming musical de Google', 1500000.0, 80, 4.4, true, NOW(), NOW()),
('Netflix', 'Divertissement', 'Plateforme de streaming vidéo', 5000000.0, 120, 4.5, true, NOW(), NOW()),
('Amazon', 'E-commerce', 'Géant du e-commerce et des services cloud', 10000000.0, 400, 4.7, true, NOW(), NOW()),
('Google', 'Technologie', 'Moteur de recherche et services numériques', 8000000.0, 300, 4.8, true, NOW(), NOW()),
('Facebook', 'Réseaux sociaux', 'Plateforme de réseaux sociaux', 6000000.0, 250, 4.1, true, NOW(), NOW()),
('Instagram', 'Réseaux sociaux', 'Plateforme de partage de photos et vidéos', 4000000.0, 200, 4.5, true, NOW(), NOW()),
('TikTok', 'Réseaux sociaux', 'Plateforme de vidéos courtes', 3000000.0, 150, 4.6, true, NOW(), NOW()),
('Luxury Brands', 'Luxe', 'Marques de luxe (Louis Vuitton, Gucci, etc.)', 2000000.0, 50, 4.9, true, NOW(), NOW()),
('Fashion Brands', 'Mode', 'Marques de mode (Zara, H&M, etc.)', 1500000.0, 100, 4.3, true, NOW(), NOW()),
('Automotive', 'Automobile', 'Marques automobiles (BMW, Mercedes, etc.)', 3000000.0, 80, 4.4, true, NOW(), NOW()),
('Beauty Brands', 'Beauté', 'Marques de cosmétiques et beauté', 2500000.0, 120, 4.5, true, NOW(), NOW());
