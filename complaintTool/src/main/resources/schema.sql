create schema complaintSystem;
use complaintSystem;

drop table if exists complaints;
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

drop table if exists comments;
create table if not exists comments(
    commentID bigint auto_increment primary key,
    complaintReference bigint foreign key,
    complaintComment longtext,
    dateCommented varchar (20)
) engine=InnoDB;

drop table if exists authorities;
create table if not exists authorities(
    authorityID int(11) auto_increment primary key,
    authorityName varchar(25)
) engine=InnoDB;

drop table if exists users;
create table if not exists users(
    username varchar(50) not null primary key,
    password varchar(500) not null,
    enabled boolean not null
) engine=InnoDB;

drop table if exists user_authorities;
create table if not exists user_authorities(
    username varchar(50) not null primary key,
    authorityID int(11) not null foreign key
) engine=InnoDB;

-- Taken from Carl Jones' tutorial project.
CREATE VIEW if not exists user_authorities as
select u.username as username, CONCAT('ROLE_', r.name) as authority
from users u
        inner join users_roles ur on u.username = ur.username
        inner join roles r on ur.role_id = r.role_id;