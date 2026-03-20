--liquibase formatted sql

--changeset vladfilyushkin:20260317_update_pharmacy_token_table
ALTER TABLE pharmacy_token DROP COLUMN IF EXISTS id;
ALTER TABLE pharmacy_token ADD COLUMN IF NOT EXISTS inn BIGINT NOT NULL;
ALTER TABLE pharmacy_token ADD PRIMARY KEY (inn);

COMMENT ON COLUMN pharmacy_token.inn IS 'INN of the pharmacy or pharmacy chain associated with this token';

--changeset vladfilyushkin:20260317_update_pharmacy_token_fk_in_pharmacy
ALTER TABLE pharmacy DROP CONSTRAINT IF EXISTS fk_pharmacy_token;
ALTER TABLE pharmacy DROP COLUMN IF EXISTS pharmacy_token_id;

--changeset vladfilyushkin:20260317_add_pharmacy_token_inn_to_pharmacy_chain
ALTER TABLE pharmacy_chain ADD COLUMN IF NOT EXISTS inn BIGINT;

COMMENT ON COLUMN pharmacy_chain.inn IS 'INN of the pharmacy chain';
