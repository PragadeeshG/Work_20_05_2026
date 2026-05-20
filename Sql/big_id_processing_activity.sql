create table if not exists big_id_processing_activity(
activity_id bigint not null,
activity_name varchar(255) null,
purpose_of_processing varchar(255) null,
data_category varchar(255) null,
system_name varchar(255) null,
business_owner varchar(255) null,
review_date varchar(255) null,
status varchar(255) null,
creation_date varchar(255) null,
modified_date varchar(255) null,
entity_state varchar(255) null,
constraint big_id_processing_activity_pk primary key(activity_id));
