-- liquibase formatted sql

-- changeset vladfilyushkin:20260304_add_table_pharmacy_token
CREATE TABLE IF NOT EXISTS pharmacy_token
(
    id           UUID PRIMARY KEY,
    token        VARCHAR(255) NOT NULL,
    expired_date DATE         NOT NULL,
    pharmacy_id  UUID         NOT NULL,
    CONSTRAINT fk_pharmacy_token_pharmacy FOREIGN KEY (pharmacy_id) REFERENCES pharmacy (id)
    );

COMMENT ON TABLE pharmacy_token IS 'Table for storing pharmacy authentication tokens';
COMMENT ON COLUMN pharmacy_token.id IS 'Unique identifier of the pharmacy token';
COMMENT ON COLUMN pharmacy_token.token IS 'Authentication token value';
COMMENT ON COLUMN pharmacy_token.expired_date IS 'Token expiration date';
COMMENT ON COLUMN pharmacy_token.pharmacy_id IS 'Reference to the pharmacy that owns this token';