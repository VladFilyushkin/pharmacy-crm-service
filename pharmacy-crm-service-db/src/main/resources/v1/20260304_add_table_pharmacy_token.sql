-- liquibase formatted sql

-- changeset vladfilyushkin:20260304_add_table_pharmacy_token
CREATE TABLE IF NOT EXISTS pharmacy_token
(
    id           UUID PRIMARY KEY,
    token        VARCHAR(255) NOT NULL,
    expired_date DATE         NOT NULL
    );

COMMENT ON TABLE pharmacy_token IS 'Table for storing pharmacy authentication tokens';
COMMENT ON COLUMN pharmacy_token.id IS 'Unique identifier of the pharmacy token';
COMMENT ON COLUMN pharmacy_token.token IS 'Authentication token value';
COMMENT ON COLUMN pharmacy_token.expired_date IS 'Token expiration date';

-- changeset vladfilyushkin:20260305_add_column_pharmacy_token_id_to_pharmacy
ALTER TABLE pharmacy ADD COLUMN IF NOT EXISTS pharmacy_token_id UUID;

COMMENT ON COLUMN pharmacy.pharmacy_token_id IS 'Reference to the pharmacy token';