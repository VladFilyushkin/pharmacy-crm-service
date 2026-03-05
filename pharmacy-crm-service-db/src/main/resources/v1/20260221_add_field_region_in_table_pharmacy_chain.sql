--liquibase formatted sql

--changeset vladfilyushkin:20260221_add_field_region_in_table_pharmacy_chain
ALTER TABLE pharmacy_chain
    ADD COLUMN region VARCHAR(100);

COMMENT ON COLUMN pharmacy_chain.region IS 'Region where the pharmacy chain operates';
