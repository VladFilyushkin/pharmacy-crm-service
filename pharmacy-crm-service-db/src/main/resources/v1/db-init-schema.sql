--liquibase formatted sql

--changeset vladfilyushkin:20260218_add-table-pharmacy-chain
CREATE TABLE pharmacy_chain
(
    id             UUID         NOT NULL DEFAULT gen_random_uuid() PRIMARY KEY,
    address        VARCHAR(255) NOT NULL,
    locale         BOOLEAN      NOT NULL DEFAULT false,
    short_name     VARCHAR(32),
    juridical_name VARCHAR(64)  NOT NULL,
    juridical_form VARCHAR(8)   NOT NULL
);

--changeset vladfilyushkin:20260219_table_pharmacy_chain_comments
COMMENT ON TABLE pharmacy_chain IS 'Pharmacy chain';
COMMENT ON COLUMN pharmacy_chain.id IS 'Unique identifier of the pharmacy chain';
COMMENT ON COLUMN pharmacy_chain.address IS 'Legal address of the pharmacy chain';
COMMENT ON COLUMN pharmacy_chain.locale IS 'Flag indicating local chain';
COMMENT ON COLUMN pharmacy_chain.short_name IS 'Short name of the pharmacy chain';
COMMENT ON COLUMN pharmacy_chain.juridical_name IS 'Full legal name of the pharmacy chain';
COMMENT ON COLUMN pharmacy_chain.juridical_form IS 'Legal form of the organization';

--changeset vladfilyushkin:20260218_add-table-pharmacy
CREATE TABLE pharmacy
(
    id                 UUID         NOT NULL DEFAULT gen_random_uuid() PRIMARY KEY,
    address            VARCHAR(255) NOT NULL,
    name               VARCHAR(64)  NOT NULL,
    inn                BIGINT       NOT NULL,
    category           VARCHAR(5)   NOT NULL,
    juridical_form     VARCHAR(8)   NOT NULL,
    pharmacy_chain_id  UUID,
    CONSTRAINT fk_pharmacy_chain
        FOREIGN KEY (pharmacy_chain_id)
            REFERENCES pharmacy_chain (id)
            ON DELETE SET NULL
);

--changeset vladfilyushkin:20260219_table_pharmacy_comments
COMMENT ON TABLE pharmacy IS 'Pharmacy';
COMMENT ON COLUMN pharmacy.id IS 'Unique identifier of the pharmacy';
COMMENT ON COLUMN pharmacy.address IS 'Physical address of the pharmacy';
COMMENT ON COLUMN pharmacy.name IS 'Name of the pharmacy';
COMMENT ON COLUMN pharmacy.inn IS 'Tax identification number (INN) of the pharmacy';
COMMENT ON COLUMN pharmacy.category IS 'Category of the pharmacy';
COMMENT ON COLUMN pharmacy.juridical_form IS 'Legal form of the organization';
COMMENT ON COLUMN pharmacy.pharmacy_chain_id IS 'Reference to the pharmacy chain this pharmacy belongs to';
