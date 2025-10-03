INSERT INTO wizard (wizard_label, wizard_name, status, vault_number, blood_status)
VALUES ('Harry_Potter', 'Harry Potter', 'Live','284792147182D3','Half-blood'),
       ('Hermione_Granger', 'Hermione Granger', 'Live','284792147184G3','Muggle-born'),
       ('Ron_Weasley', 'Ron Weasley', 'Live','28479214718eD3','Pure-blood'),
       ('Draco_Malfoy', 'Draco Malfoy', 'Dead','284792147194J1','Pure-blood'),
       ('Luna_Lovegood', 'Luna Lovegood', 'Live','28479214718ID5','Pure-blood'),
       ('Cedric_Diggory', 'Cedric Diggory', 'Live','2847921471S4X3','Pure-blood');


INSERT INTO wizard_house_affiliation (wizard_label, house_name, region, start_date)
VALUES ('Harry_Potter', 'Gryffindor', 'North Tower', CURRENT_DATE),
       ('Harry_Potter', 'Gryffindor', 'East Wing', CURRENT_DATE),
       ('Hermione_Granger', 'Gryffindor', 'Library Wing', CURRENT_DATE),
       ('Ron_Weasley', 'Gryffindor', 'North Tower', CURRENT_DATE),
       ('Draco_Malfoy', 'Slytherin', 'East Wing', CURRENT_DATE),
       ('Luna_Lovegood', 'Ravenclaw', 'East Wing', CURRENT_DATE),
       ('Cedric_Diggory', 'Hufflepuff', 'Library Wing', CURRENT_DATE);

INSERT INTO wizard_profile (wizard_label, wand_core, pet, specialty)
VALUES ('Harry_Potter', 'Phoenix Feather', 'Owl (Hedwig)', 'Defense Against Dark Arts'),
       ('Hermione_Granger', 'Dragon Heartstring', 'Cat (Crookshanks)', 'Charms & Potions'),
       ('Ron_Weasley', 'Unicorn Hair', 'Rat (Scabbers)', 'Chess & Strategy'),
       ('Draco_Malfoy', 'Unicorn Hair', 'Eagle Owl', 'Curses'),
       ('Luna_Lovegood', 'Thestral Tail Hair', 'Rabbit', 'Creatures & Unusual Magic'),
       ('Cedric_Diggory', 'Phoenix Feather', 'Owl', 'Charms');

INSERT INTO wizard_spell (wizard_label, spell_name, level, learned_at)
VALUES ('Harry_Potter', 'Expelliarmus', 2, CURRENT_DATE),
       ('Harry_Potter', 'Patronus Charm', 3, CURRENT_DATE),
       ('Hermione_Granger', 'Alohomora', 2, CURRENT_DATE),
       ('Hermione_Granger', 'Levicorpus', 3, CURRENT_DATE),
       ('Ron_Weasley', 'Wingardium Leviosa', 1, CURRENT_DATE),
       ('Draco_Malfoy', 'Sectumsempra', 3, CURRENT_DATE),
       ('Luna_Lovegood', 'Riddikulus', 2, CURRENT_DATE),
       ('Cedric_Diggory', 'Accio', 2, CURRENT_DATE),
       ('Cedric_Diggory', 'Expelliarmus', 2, CURRENT_DATE);

INSERT INTO wizard_quest_contract (wizard_label, title, status, reward, start_date, end_date)
VALUES ('Harry_Potter', 'Defend Hogwarts from Voldemort', 'OPEN', 1000, CURRENT_DATE, DATEADD('DAY', 30, CURRENT_DATE)),
       ('Harry_Potter', 'Join Dumbledores Army', 'ACTIVE', 500, CURRENT_DATE, DATEADD('DAY', 90, CURRENT_DATE)),
       ('Hermione_Granger', 'Research Horcruxes', 'ACTIVE', 800, CURRENT_DATE, DATEADD('DAY', 60, CURRENT_DATE)),
       ('Ron_Weasley', 'Help Harry on the Quest', 'OPEN', 600, CURRENT_DATE, DATEADD('DAY', 45, CURRENT_DATE)),
       ('Draco_Malfoy', 'Infiltrate Dumbledores Army', 'SECRET', 400, CURRENT_DATE, DATEADD('DAY', 20, CURRENT_DATE)),
       ('Luna_Lovegood', 'Explore Forbidden Forest', 'OPEN', 300, CURRENT_DATE, DATEADD('DAY', 15, CURRENT_DATE)),
       ('Cedric_Diggory', 'Prepare for Triwizard Tournament', 'DONE', 1200, DATEADD('DAY', -200, CURRENT_DATE),
        DATEADD('DAY', -180, CURRENT_DATE));
