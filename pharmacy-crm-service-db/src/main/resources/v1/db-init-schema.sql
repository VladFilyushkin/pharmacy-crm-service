--liquibase formatted sql

--changeset vladfilyushkin:20260218_add-table-pharmacy-chain
CREATE TABLE pharmacy_chain
(
    id             UUID         NOT NULL DEFAULT gen_random_uuid() PRIMARY KEY,
    address        VARCHAR(255) NOT NULL,
    locale         BOOLEAN      NOT NULL DEFAULT false,
    short_name     VARCHAR(32)  NOT NULL,
    juridical_name VARCHAR(64)  NOT NULL,
    juridical_form VARCHAR(8)   NOT NULL
);

--changeset vladfilyushkin:20260218_add-table-pharmacy
CREATE TABLE pharmacies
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