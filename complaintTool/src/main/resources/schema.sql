create schema complaintSystem;
use complaintSystem;

drop table if exists complaints;
create table if not exists complaints(
    complaintReference bigint auto_increment primary key,
    complainantName varchar(25),
    policyHolder varchar(25),
    policyNumber varchar(13),
    handlerName varchar(25),
    dateLogged varchar(20),
    fiveDayDue varchar(20),
    fourWeekDue varchar(20),
    eightWeekDue varchar(20),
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
    comments varchar(250),
    isOpen boolean
) engine=InnoDB;