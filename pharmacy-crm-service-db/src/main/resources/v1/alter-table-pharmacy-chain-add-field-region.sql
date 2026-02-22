--liquibase formatted sql

--changeset vladfilyushkin:20260221_add-field-region-in-table-pharmacy-chain
ALTER TABLE pharmacy_chain
    ADD COLUMN region VARCHAR(100);

COMMENT ON COLUMN pharmacy_chain.region IS 'Region where the pharmacy chain operates';
