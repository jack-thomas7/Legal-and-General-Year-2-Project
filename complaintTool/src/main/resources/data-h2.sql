-- Sample data for complaints table.
delete from complaints;
insert into complaints (complainantName, policyHolder, policyNumber, handlerName, dateLogged, fiveDayDue,
                        fourWeekDue, eightWeekDue, dateSubmitted, dateResolved, street, houseNumber, city,
                        postcode, complainantAddress, telephoneNumber, methodLogged, distress, inconvenience,
                        financialLoss, dissatisfaction, isRegulatory, FCA_Comment, additionalComments, isOpen)
values
    ('Matthew Murdock', 'Matthew Murdock', '16665-ABP-001', 'Franklin Nelson', '2023-04-12',
     '2023-04-17', '2023-05-10', '2023-06-07', '2023-04-16 10:34', '2023-07-29 15:45', 'Brownstone', '66',
     'Hell''s Kitchen NYC', 'DD18 6JM', '66 Brownstone, Hell''s Kitchen NYC', '07456893457', 'Telephone',
     false, true, false, false, true,
     'You''d think accessibility for the blind would be a bare minimum these days.',
     'Kingpin blew my house up.', false);
insert into complaints (complainantName, policyHolder, policyNumber, handlerName, dateLogged, fiveDayDue,
                        fourWeekDue, eightWeekDue, dateSubmitted, dateResolved, street, houseNumber, city,
                        postcode, complainantAddress, telephoneNumber, methodLogged, distress, inconvenience,
                        financialLoss, dissatisfaction, isRegulatory, FCA_Comment, additionalComments, isOpen)
values ('Heather Glenn', 'Maxwell Glenn', '12745-DDF-002', 'Karen Page', '2023-07-22',
        '2023-07-27', '2023-08-22', '2023-09-22', '2023-07-02 11:27', 'Unresolved.', 'High Balcony', '12',
        'Central Park West NYC', 'GI60 2GN', '12 High Balcony, Central Park West NYC', '07432343457', 'Letter',
        false, true, false, false, true,
        'The heads of my company keep trying to get me to sign away my rights. I know something suspicious is afoot!',
        'My fiance keeps running off.', true);
insert into complaints (complainantName, policyHolder, policyNumber, handlerName, dateLogged, fiveDayDue,
                        fourWeekDue, eightWeekDue, dateSubmitted, dateResolved, street, houseNumber, city,
                        postcode, complainantAddress, telephoneNumber, methodLogged, distress, inconvenience,
                        financialLoss, dissatisfaction, isRegulatory, FCA_Comment, additionalComments, isOpen)
values ('Melvin Potter', 'Betsy Beatty', '34523-RGL-171', 'Becky Blake', '2023-10-31',
        '2023-11-05', '2023-11-31', '2023-12-31', '2023-10-22 20:03', 'Unresolved.', 'Costume Shop', '150',
        'Hell''s Kitchen NYC', 'GL89 7EZ', '150 Costume Shop, Hell''s Kitchen NYC', '07986475936', 'Webchat',
        true, false, false, false, true,
        'I am being prosecuted for someone else''s crimes!', 'They all think I''m still bad.', true);
insert into complaints (complainantName, policyHolder, policyNumber, handlerName, dateLogged, fiveDayDue,
                        fourWeekDue, eightWeekDue, dateSubmitted, dateResolved, street, houseNumber, city,
                        postcode, complainantAddress, telephoneNumber, methodLogged, distress, inconvenience,
                        financialLoss, dissatisfaction, isRegulatory, FCA_Comment, additionalComments, isOpen)
values
    ('Daniel Rand', 'Jessica Jones', '15674-AFD-045', 'Franklin Nelson', '2023-04-12',
     '2023-04-17', '2023-05-10', '2023-06-07', '2023-04-16 10:34', '2023-07-29 15:45', 'Brownstone', '66',
     'Hell''s Kitchen NYC', 'DD18 6JM', '66 Brownstone, Hell''s Kitchen NYC', '07456893457', 'Telephone',
     false, false, false, true, false,
     'You''d think accessibility for the blind would be a bare minimum these days.',
     'Kingpin blew my house up.', false);
insert into complaints (complainantName, policyHolder, policyNumber, handlerName, dateLogged, fiveDayDue,
                        fourWeekDue, eightWeekDue, dateSubmitted, dateResolved, street, houseNumber, city,
                        postcode, complainantAddress, telephoneNumber, methodLogged, distress, inconvenience,
                        financialLoss, dissatisfaction, isRegulatory, FCA_Comment, additionalComments, isOpen)
values ('Franklin Castle', 'Maria Castle', '34956-FDW-138', 'Karen Page', '2023-07-22',
        '2023-07-27', '2023-08-22', '2023-09-22', '2023-07-02 11:27', 'Unresolved.', 'High Balcony', '12',
        'Central Park West NYC', 'GI60 2GN', '12 High Balcony, Central Park West NYC', '07432343457', 'Letter',
        false, false, false, true, false,
        'The heads of my company keep trying to get me to sign away my rights. I know something suspicious is afoot!',
        'My fiance keeps running off.', true);
insert into complaints (complainantName, policyHolder, policyNumber, handlerName, dateLogged, fiveDayDue,
                        fourWeekDue, eightWeekDue, dateSubmitted, dateResolved, street, houseNumber, city,
                        postcode, complainantAddress, telephoneNumber, methodLogged, distress, inconvenience,
                        financialLoss, dissatisfaction, isRegulatory, FCA_Comment, additionalComments, isOpen)
values ('Logan Howlett', 'Jean Grey', '73689-GTE-150', 'Becky Blake', '2023-10-31',
        '2023-11-05', '2023-11-31', '2023-12-31', '2023-10-22 20:03', 'Unresolved.', 'Costume Shop', '150',
        'Hell''s Kitchen NYC', 'GL89 7EZ', '150 Costume Shop, Hell''s Kitchen NYC', '07986475936', 'Webchat',
        false, false, false, true, false,
        'I am being prosecuted for someone else''s crimes!', 'They all think I''m still bad.', true);

-- Sample data for originalPolicyNumbers table.
insert into originalPolicyNumbers (complaintReference, originalPolicyNumber) values (1, '16665-ABP-001');
insert into originalPolicyNumbers (complaintReference, originalPolicyNumber) values (2, '12745-DDF-002');
insert into originalPolicyNumbers (complaintReference, originalPolicyNumber) values (3, '34523-RGL-171');
insert into originalPolicyNumbers (complaintReference, originalPolicyNumber) values (4, '15674-AFD-045');
insert into originalPolicyNumbers (complaintReference, originalPolicyNumber) values (5, '34956-FDW-138');
insert into originalPolicyNumbers (complaintReference, originalPolicyNumber) values (6, '73689-GTE-150');

-- Sample data for users table.
delete from users;

-- Customer examples
insert into users (username, realName, password, enabled) values ('MurdockM', 'Matthew Murdock', '$2a$12$ATeoKQctZ.xDNdDImKuIheZJ3UiV.GpdsuTl5O2.WjLJmp/E3mnWC', true);
insert into users (username, realName, password, enabled) values ('GlennH', 'Heather Glenn', '$2a$12$ATeoKQctZ.xDNdDImKuIheZJ3UiV.GpdsuTl5O2.WjLJmp/E3mnWC', true);
insert into users (username, realName, password, enabled) values ('PotterM', 'Melvin Potter', '$2a$12$ATeoKQctZ.xDNdDImKuIheZJ3UiV.GpdsuTl5O2.WjLJmp/E3mnWC', true);

insert into users (username, realName, password, enabled) values ('RandD', 'Daniel Rand', '$2a$12$ATeoKQctZ.xDNdDImKuIheZJ3UiV.GpdsuTl5O2.WjLJmp/E3mnWC', true);
insert into users (username, realName, password, enabled) values ('CastleF', 'Franklin Castle', '$2a$12$ATeoKQctZ.xDNdDImKuIheZJ3UiV.GpdsuTl5O2.WjLJmp/E3mnWC', true);
insert into users (username, realName, password, enabled) values ('HowlettL', 'Logan Howlett', '$2a$12$ATeoKQctZ.xDNdDImKuIheZJ3UiV.GpdsuTl5O2.WjLJmp/E3mnWC', true);

-- Employee examples (Admin descending)
insert into users (username, realName, password, enabled) values ('HolmanH', 'Huw Holman', '$2a$12$ATeoKQctZ.xDNdDImKuIheZJ3UiV.GpdsuTl5O2.WjLJmp/E3mnWC', true);
insert into users (username, realName, password, enabled) values ('MaherA', 'Alexander Maher', '$2a$12$ATeoKQctZ.xDNdDImKuIheZJ3UiV.GpdsuTl5O2.WjLJmp/E3mnWC', true);
insert into users (username, realName, password, enabled) values ('ColeD', 'David Cole', '$2a$12$ATeoKQctZ.xDNdDImKuIheZJ3UiV.GpdsuTl5O2.WjLJmp/E3mnWC', true);

-- User with absolutely NO authority (for testing purposes ofc)
-- What did I do to you Huwbert?
-- You took everything from me.
insert into users (username, realName, password, enabled) values ('ThomasJ', 'Jack Thomas', '$2a$12$ATeoKQctZ.xDNdDImKuIheZJ3UiV.GpdsuTl5O2.WjLJmp/E3mnWC', true);

insert into users (username, realName, password, enabled) values ('MelvinS', 'Samuel Melvin', '$2a$12$ATeoKQctZ.xDNdDImKuIheZJ3UiV.GpdsuTl5O2.WjLJmp/E3mnWC', true);

-- Sample data for comments table (With customer comments if we add customer level of access in the future).
delete from comments;
insert into comments (complaintReference, username, complaintComment, dateCommented) values (1, 'The_One_Below', 'Hi Matthew, we''re sorry to hear about your problem. Our team is working on a solution', '13-04-2023 10:00:00');
insert into comments (complaintReference, username, complaintComment, dateCommented) values (1, 'JacenSolo_9ABY', 'hi im also here', '14-04-2023 09:15:00');
insert into comments (complaintReference, username, complaintComment, dateCommented) values (2, 'JacenSolo_9ABY', 'Hello Heather, we''re sorry to hear about your problem. Can you please give us more information about your specific issue?', '23-07-2023 11:27:33');
insert into comments (complaintReference, username, complaintComment, dateCommented) values (3, 'GantoriStreen', 'Hey Melvin, we''re sorry to hear about your problem. Can you please tell us more about your specific issue so we can get to work helping you?', '01-11-2023 10:03:47');
-- insert into comments (complaintReference, username, complaintComment, dateCommented) values (3, 'Hello. There''s a man going around beating up women and people think it''s me but it isn''t. He looks like me though.', '01-11-2023 13:08:47');
insert into comments (complaintReference, username, complaintComment, dateCommented) values (1, 'MurdockM', 'Hi Matthew, we''re sorry to hear about your problem. Our team is working on a solution', '13-04-2023 10:00:00');
-- insert into comments (complaintReference, username, complaintComment, dateCommented) values (1, 'I can't read your comment. I am blind.', '14-04-2023 09:15:00');
insert into comments (complaintReference, username, complaintComment, dateCommented) values (2, 'GlennH', 'Hello Heather, we''re sorry to hear about your problem. Can you please give us more information about your specific issue?', '23-07-2023 11:27:33');
insert into comments (complaintReference, username, complaintComment, dateCommented) values (3, 'PotterM', 'Hey Melvin, we''re sorry to hear about your problem. Can you please tell us more about your specific issue so we can get to work helping you?', '01-11-2023 10:03:47');
-- insert into comments (complaintReference, username, complaintComment, dateCommented) values (3, 'Hello. There's a man going around beating up women and people think it's me but it isn't. He looks like me though.', '01-11-2023 13:08:47');
-- insert into comments (complaintReference, username, complaintComment, dateCommented) values (3, 'Damn.', '02-11-2023 12:32:47');
insert into comments (complaintReference, username, complaintComment, dateCommented) values (1, 'MelvinS', 'I am approaching', '14-12-2023 10:05:58');
-- Sample data for authorities table.
delete from authorities;
insert into authorities (authorityName) values ('Admin');
insert into authorities (authorityName) values ('AssessorT2');
insert into authorities (authorityName) values ('AssessorT1');

-- Sample data for user_authorities table.
delete from user_authorities;
insert into user_authorities values ('MurdockM', 4);
insert into user_authorities values ('GlennH', 4);
insert into user_authorities values ('PotterM', 4);

insert into user_authorities values ('RandD', 4);
insert into user_authorities values ('CastleF', 4);
insert into user_authorities values ('HowlettL', 4);

insert into user_authorities values ('MelvinS', 1);
insert into user_authorities values ('HolmanH', 1);
insert into user_authorities values ('MaherA', 2);
insert into user_authorities values ('ColeD', 3);

-- Sample data for user_complaints table.
delete from user_complaints;
insert into user_complaints values ('MurdockM', 1);
insert into user_complaints values ('GlennH', 2);
insert into user_complaints values ('PotterM', 3);

insert into user_complaints values ('RandD', 4);
insert into user_complaints values ('CastleF', 5);
insert into user_complaints values ('HowlettL', 6);

insert into user_complaints values ('MelvinS', 1);
insert into user_complaints values ('MelvinS', 2);
insert into user_complaints values ('MelvinS', 3);
insert into user_complaints values ('MelvinS', 4);
insert into user_complaints values ('MelvinS', 5);
insert into user_complaints values ('MelvinS', 6);
