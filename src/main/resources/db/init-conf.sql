CREATE EXTENSION IF NOT EXISTS "uuid-ossp";
ALTER ROLE store_obnimi_user WITH LOGIN;
CREATE SCHEMA IF NOT EXISTS store;

GRANT CREATE ON SCHEMA public TO store_obnimi_user;
GRANT USAGE ON SCHEMA public TO store_obnimi_user;
GRANT CREATE ON SCHEMA store TO store_obnimi_user;
GRANT USAGE ON SCHEMA store TO store_obnimi_user;
GRANT SELECT, UPDATE, INSERT, DELETE ON ALL TABLES IN SCHEMA store TO store_obnimi_user;