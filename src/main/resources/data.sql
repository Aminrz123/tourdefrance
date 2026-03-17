-- Seed data for Tour de France 2022 (Danish stages)
-- Only inserts if tables are empty

INSERT INTO team (id, name, country)
SELECT 1, 'Jumbo-Visma', 'Netherlands'
WHERE NOT EXISTS (SELECT 1 FROM team WHERE id = 1);

INSERT INTO team (id, name, country)
SELECT 2, 'UAE Team Emirates', 'UAE'
WHERE NOT EXISTS (SELECT 1 FROM team WHERE id = 2);

INSERT INTO team (id, name, country)
SELECT 3, 'Ineos Grenadiers', 'Great Britain'
WHERE NOT EXISTS (SELECT 1 FROM team WHERE id = 3);

INSERT INTO team (id, name, country)
SELECT 4, 'Quick-Step Alpha Vinyl', 'Belgium'
WHERE NOT EXISTS (SELECT 1 FROM team WHERE id = 4);

-- Jumbo-Visma riders
INSERT INTO rider (id, name, age, nationality, total_time_seconds, mountain_points, sprint_points, team_id)
SELECT 1, 'Wout van Aert', 27, 'Belgium', 14580, 2, 50, 1
WHERE NOT EXISTS (SELECT 1 FROM rider WHERE id = 1);

INSERT INTO rider (id, name, age, nationality, total_time_seconds, mountain_points, sprint_points, team_id)
SELECT 2, 'Jonas Vingegaard', 25, 'Denmark', 14560, 3, 20, 1
WHERE NOT EXISTS (SELECT 1 FROM rider WHERE id = 2);

INSERT INTO rider (id, name, age, nationality, total_time_seconds, mountain_points, sprint_points, team_id)
SELECT 3, 'Primoz Roglic', 32, 'Slovenia', 14600, 1, 15, 1
WHERE NOT EXISTS (SELECT 1 FROM rider WHERE id = 3);

INSERT INTO rider (id, name, age, nationality, total_time_seconds, mountain_points, sprint_points, team_id)
SELECT 4, 'Steven Kruijswijk', 34, 'Netherlands', 14750, 0, 5, 1
WHERE NOT EXISTS (SELECT 1 FROM rider WHERE id = 4);

-- UAE Team Emirates riders
INSERT INTO rider (id, name, age, nationality, total_time_seconds, mountain_points, sprint_points, team_id)
SELECT 5, 'Tadej Pogacar', 23, 'Slovenia', 14555, 4, 30, 2
WHERE NOT EXISTS (SELECT 1 FROM rider WHERE id = 5);

INSERT INTO rider (id, name, age, nationality, total_time_seconds, mountain_points, sprint_points, team_id)
SELECT 6, 'Marc Hirschi', 23, 'Switzerland', 14700, 2, 18, 2
WHERE NOT EXISTS (SELECT 1 FROM rider WHERE id = 6);

INSERT INTO rider (id, name, age, nationality, total_time_seconds, mountain_points, sprint_points, team_id)
SELECT 7, 'Brandon McNulty', 23, 'USA', 14800, 0, 10, 2
WHERE NOT EXISTS (SELECT 1 FROM rider WHERE id = 7);

INSERT INTO rider (id, name, age, nationality, total_time_seconds, mountain_points, sprint_points, team_id)
SELECT 8, 'Mikkel Bjerg', 24, 'Denmark', 14850, 0, 8, 2
WHERE NOT EXISTS (SELECT 1 FROM rider WHERE id = 8);

-- Ineos Grenadiers riders
INSERT INTO rider (id, name, age, nationality, total_time_seconds, mountain_points, sprint_points, team_id)
SELECT 9, 'Geraint Thomas', 35, 'Wales', 14620, 1, 12, 3
WHERE NOT EXISTS (SELECT 1 FROM rider WHERE id = 9);

INSERT INTO rider (id, name, age, nationality, total_time_seconds, mountain_points, sprint_points, team_id)
SELECT 10, 'Carlos Rodriguez', 21, 'Spain', 14680, 2, 14, 3
WHERE NOT EXISTS (SELECT 1 FROM rider WHERE id = 10);

INSERT INTO rider (id, name, age, nationality, total_time_seconds, mountain_points, sprint_points, team_id)
SELECT 11, 'Tom Pidcock', 22, 'Great Britain', 14640, 3, 22, 3
WHERE NOT EXISTS (SELECT 1 FROM rider WHERE id = 11);

INSERT INTO rider (id, name, age, nationality, total_time_seconds, mountain_points, sprint_points, team_id)
SELECT 12, 'Richie Porte', 37, 'Australia', 14900, 0, 6, 3
WHERE NOT EXISTS (SELECT 1 FROM rider WHERE id = 12);

-- Quick-Step riders
INSERT INTO rider (id, name, age, nationality, total_time_seconds, mountain_points, sprint_points, team_id)
SELECT 13, 'Fabio Jakobsen', 25, 'Netherlands', 14780, 0, 45, 4
WHERE NOT EXISTS (SELECT 1 FROM rider WHERE id = 13);

INSERT INTO rider (id, name, age, nationality, total_time_seconds, mountain_points, sprint_points, team_id)
SELECT 14, 'Julian Alaphilippe', 29, 'France', 14660, 4, 25, 4
WHERE NOT EXISTS (SELECT 1 FROM rider WHERE id = 14);

INSERT INTO rider (id, name, age, nationality, total_time_seconds, mountain_points, sprint_points, team_id)
SELECT 15, 'Remco Evenepoel', 22, 'Belgium', 14590, 2, 28, 4
WHERE NOT EXISTS (SELECT 1 FROM rider WHERE id = 15);

INSERT INTO rider (id, name, age, nationality, total_time_seconds, mountain_points, sprint_points, team_id)
SELECT 16, 'Kasper Asgreen', 27, 'Denmark', 14710, 1, 16, 4
WHERE NOT EXISTS (SELECT 1 FROM rider WHERE id = 16);
