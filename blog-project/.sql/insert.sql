INSERT INTO authors (firstname, lastname, email) VALUES 
    ('Giuseppe', 'Verdi', 'g@v.com'),
    ('Franco', 'Taralli', 'f@t.com'),
    ('Luigi', 'Olive', 'l@o.com'),
    ('Ciccio', 'Simposon', 'l@s.com');

INSERT INTO posts (title, body, publish_date, author_id) VALUES 
    ('Primo post', 'Questo è il primo post', '20240131', 177),
    ('Secondo post', 'Questo é il secondo post', '20250131', 177),
    ('Terzo post', 'Questo é il terzo post', '20250228', 177),
    ('Quarto post', 'Questo é il quarto post', '20241231', 175);

INSERT INTO comments (email, body, date, post_id) VALUES 
    ('a@b.com', 'Questo é il primo commento', '20240131', 24),
    ('v@v.com', 'Questo é il secondo commento', '20240205', 24),
    ('d@d.com', 'Questo é il terzo commento', '20240330', 24),
    ('q@f.com', 'Questo é il quarto commento', '20250610', 24);