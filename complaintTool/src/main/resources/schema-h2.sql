SET MODE MYSQL;
SET IGNORECASE = TRUE;


drop view if exists user_complaints_view;
drop table if exists originalPolicyNumbers;
drop table if exists comments;
drop view if exists user_roles;

drop table if exists user_authorities;
drop table if exists user_complaints;
drop table if exists comments;
drop table if exists complaints;
drop table if exists users;
drop table if exists authorities;

create table if not exists complaints(
                                         complaintReference bigint auto_increment primary key,
                                         complainantName varchar(25),
                                         policyHolder varchar(25),
                                         policyNumber varchar(13), -- Linked complaints will share the same policy number.
                                         handlerName varchar(25),
                                         dateLogged varchar(20),
                                         fiveDayDue varchar(20),
                                         fourWeekDue varchar(20),
                                         eightWeekDue varchar(20),
                                         dateSubmitted varchar(20),
                                         dateResolved varchar(20),
                                         street varchar(20),
                                         houseNumber varchar(5),
                                         city varchar(30),
                                         postcode varchar (8),
                                         complainantAddress varchar(60),
                                         telephoneNumber varchar(11),
                                         methodLogged varchar(10),
                                         distress boolean,
                                         inconvenience boolean,
                                         financialLoss boolean,
                                         dissatisfaction boolean,
                                         isRegulatory boolean,
                                         FCA_Comment varchar(250),
                                         additionalComments varchar(250),
                                         isOpen boolean
) engine=InnoDB;

create table if not exists originalPolicyNumbers(
                                                    complaintReference bigint primary key,
                                                    originalPolicyNumber varchar(13),
                                                    foreign key (complaintReference) references complaints(complaintReference)
) engine=InnoDB;

create table if not exists users(
                                    username varchar(50) not null primary key,
                                    password varchar(500) not null,
                                    realName varchar(50) not null,
                                    enabled boolean not null
) engine=InnoDB;

create table if not exists comments(
                                       commentID bigint auto_increment primary key,
                                       complaintReference bigint,
                                       username varchar(50),
                                       complaintComment longtext,
                                       dateCommented varchar (20),
                                       foreign key (complaintReference) references complaints(complaintReference),
                                       foreign key (username) references users(username)
) engine=InnoDB;

create table if not exists authorities(
                                          authorityID int(11) auto_increment primary key,
                                          authorityName varchar(25)
) engine=InnoDB;

create table if not exists user_authorities(
                                               username varchar(50) not null primary key,
                                               authorityID int(11),
                                               foreign key (username) references users(username),
                                               foreign key (authorityID) references authorities(authorityID)
) engine=InnoDB;

create table if not exists user_complaints(
                                              username varchar(50),
                                              complaintReference bigint,
                                              foreign key (username) references users(username),
                                              foreign key (complaintReference) references complaints(complaintReference)
) engine=InnoDB;

-- Used for the users view of all their complaints, just takes what is needed from the complaints table and slaps on the username associated with it.
CREATE VIEW if not exists user_complaints_view as
SELECT user_complaints.username, c.complaintReference, c.complainantName, c.distress, c.inconvenience,
       c.financialLoss, c.dissatisfaction, c.isOpen, c.dateLogged
FROM complaints c INNER JOIN user_complaints ON user_complaints.complaintReference= c.complaintReference;

-- Taken from Carl Jones' tutorial project. Shows the user's username and their authority.
CREATE VIEW if not exists user_roles as
select u.username as username, CONCAT('ROLE_', r.authorityName) as authority
from users u
         inner join user_authorities ur on u.username = ur.username
         inner join authorities r on ur.authorityID = r.authorityID;
