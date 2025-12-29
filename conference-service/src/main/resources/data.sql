-- Insert test data for Conference Service
INSERT INTO conference (titre, type, date, duree, nombre_inscrits, score, keynote_id) VALUES
    ('Microservices avec Spring Cloud', 'TECHNIQUE', '2025-01-15', 90, 250, 4.5, 1),
    ('Kubernetes en Production', 'TECHNIQUE', '2025-01-20', 120, 300, 4.2, 2),
    ('DevOps Best Practices', 'TECHNIQUE', '2025-02-01', 90, 200, 4.7, 3),
    ('Cloud Architecture Patterns', 'TECHNIQUE', '2025-02-10', 120, 280, 4.4, 4),
    ('Modern Java Development', 'TECHNIQUE', '2025-02-20', 60, 150, 4.6, 5);

-- Insert test data for Reviews
INSERT INTO review (date, texte, stars, conference_id) VALUES
    ('2025-01-16', 'Excellent présentation très instructive sur les microservices', 5, 1),
    ('2025-01-17', 'Bien structuré mais aurait pu avoir plus d''exemples pratiques', 4, 1),
    ('2025-01-18', 'Présentateur très compétent et engageant', 5, 1),
    ('2025-01-21', 'Kubernetes expliqué de manière très claire', 5, 2),
    ('2025-01-22', 'Contenu avancé, un peu trop rapide par moments', 4, 2),
    ('2025-02-02', 'Les meilleures pratiques DevOps expliquées avec des cas réels', 5, 3),
    ('2025-02-03', 'Très pertinent et applicable immédiatement', 5, 3),
    ('2025-02-11', 'Excellente couverture des patterns cloud modernes', 4, 4),
    ('2025-02-12', 'Débats intéressants à la fin de la session', 4, 4),
    ('2025-02-21', 'Java moderne bien expliqué avec les dernières versions', 5, 5);

