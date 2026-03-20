-- liquibase formatted sql

-- changeset vladfilyushkin:20260311_add_fields_in_pharmacy_and_pharmacy_chain
ALTER TABLE pharmacy ADD COLUMN IF  NOT EXISTS created_date TIMESTAMP NOT NULL DEFAULT NOW();
ALTER TABLE pharmacy ADD COLUMN IF NOT EXISTS updated_date TIMESTAMP NOT NULL DEFAULT NOW();
ALTER TABLE pharmacy ADD COLUMN IF NOT EXISTS created_by VARCHAR(32);
ALTER TABLE pharmacy ADD COLUMN IF NOT EXISTS updated_by VARCHAR(32);
ALTER TABLE pharmacy_chain ADD COLUMN IF NOT EXISTS created_date TIMESTAMP NOT NULL DEFAULT NOW();
ALTER TABLE pharmacy_chain ADD COLUMN IF NOT EXISTS updated_date TIMESTAMP NOT NULL DEFAULT NOW();
ALTER TABLE pharmacy_chain ADD COLUMN IF NOT EXISTS created_by VARCHAR(32);
ALTER TABLE pharmacy_chain ADD COLUMN IF NOT EXISTS updated_by VARCHAR(32);