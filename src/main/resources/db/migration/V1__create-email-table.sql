CREATE EXTENSION IF NOT EXISTS "pgcrypto";

CREATE TABLE tb_email(
    id UUID DEFAULT gen_random_uuid() PRIMARY KEY,
    owner_ref VARCHAR(255) NOT NULL,
    email_from VARCHAR(255) NOT NULL,
    email_to VARCHAR(255) NOT NULL,
    subject VARCHAR(255) NOT NULL,
    text TEXT NOT NULL,
    send_date_email TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    status_email VARCHAR(255) NOT NULL
);