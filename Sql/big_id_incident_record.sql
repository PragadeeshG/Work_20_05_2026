create table if not exists big_id_incident_record(
incident_id bigint not null,
incident_name varchar(255) null,
incident_type varchar(255) null,
reported_by varchar(255) null,
reported_date varchar(255) null,
impact_level varchar(255) null,
resolution_owner varchar(255) null,
status varchar(255) null,
constraint big_id_incident_record_pk primary key(incident_id));