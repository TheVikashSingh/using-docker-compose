INSERT INTO people ("name","caste","isrich")
VALUES ('Heer', 'Thakur', true) ON CONFLICT (name, caste) DO NOTHING;
INSERT INTO people ("name","caste","isrich")
VALUES ('Heera', 'Thakur', true) ON CONFLICT (name, caste) DO NOTHING;
INSERT INTO people ("name","caste","isrich")
VALUES ('Bhawesh', 'Teli', false) ON CONFLICT (name, caste) DO NOTHING;
INSERT INTO people ("name","caste","isrich")
VALUES ('Shakti', 'Thakur', true) ON CONFLICT (name, caste) DO NOTHING;
INSERT INTO people ("name","caste","isrich")
VALUES ('Rahul', 'Chamaar', true) ON CONFLICT (name, caste) DO NOTHING;




