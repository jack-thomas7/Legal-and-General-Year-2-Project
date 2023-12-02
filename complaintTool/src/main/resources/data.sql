use complaintSystem;

delete from complaints;
insert into complaints (complainantName, policyHolder, policyNumber, handlerName, dateLogged, fiveDayDue,
                        fourWeekDue, eightWeekDue, dateSubmitted, dateResolved, street, houseNumber, city,
                        postcode, complainantAddress, telephoneNumber, methodLogged, distress, inconvenience,
                        financialLoss, dissatisfaction, isRegulatory, FCA_Comment, comments, isOpen)
values
    ('Matthew Murdock', 'Matthew Murdock', '16665-ABP-001', 'Franklin Nelson', '12/04/2023 15:45:54',
     '17/04/2023 15:45:54', '12/05/2023 15:45:54', '12/06/2023 15:45:54', '16/04/2023 15:45:54', '29/07/2023 15:45:54', 'Brownstone', '66',
     'Hell\'s Kitchen NYC', 'DD18 BJM', '66 Brownstone, Hell\'s Kitchen NYC', '07456893457', 'Telephone',
     false, true, false, false, true,
     'You\'d think accessibility for the blind would be a bare minimum these days.',
     'Kingpin blew my house up.', false);

insert into complaints (complainantName, policyHolder, policyNumber, handlerName, dateLogged, fiveDayDue,
                        fourWeekDue, eightWeekDue, dateSubmitted, dateResolved, street, houseNumber, city,
                        postcode, complainantAddress, telephoneNumber, methodLogged, distress, inconvenience,
                        financialLoss, dissatisfaction, isRegulatory, FCA_Comment, comments, isOpen)
values ('Heather Glenn', 'Maxwell Glenn', '12745-DDF-002', 'Karen Page', '22/07/2023 11:27:33',
        '27/07/2023 11:27:33', '22/08/2023 11:27:33', '22/09/2023 11:27:33', '02/07/2023 11:27:33', '', 'High Balcony', '12',
        'Central Park West NYC', 'GI60 FGN', '12 High Balcony, Central Park West NYC', '07432343457', 'Letter',
        false, true, false, false, true,
        'The heads of my company keep trying to get me to sign away my rights. I know something suspicious is afoot!',
        'My fiance keeps running off.', true);

insert into complaints (complainantName, policyHolder, policyNumber, handlerName, dateLogged, fiveDayDue,
                        fourWeekDue, eightWeekDue, dateSubmitted, dateResolved, street, houseNumber, city,
                        postcode, complainantAddress, telephoneNumber, methodLogged, distress, inconvenience,
                        financialLoss, dissatisfaction, isRegulatory, FCA_Comment, comments, isOpen)
values ('Melvin Potter', 'Betsy Beatty', '34523-RGL-171', 'Becky Blake', '31/10/2023 20:03:47',
        '05/11/2023 20:03:47', '31/11/2023 20:03:47', '31/12/2023 20:03:47', '22/10/2023 20:03:47', '', 'Costume Shop', '150',
        'Hell\'s Kitchen NYC', 'GL89 7EZ', '150 Costume Shop, Hell\'s Kitchen NYC', '07986475936', 'Webchat',
        true, false, false, false, true,
        'I am being prosecuted for someone else\'s crimes!', 'They all think I\'m still bad.', true);