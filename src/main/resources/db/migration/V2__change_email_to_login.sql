ALTER TABLE store.users
    RENAME COLUMN email TO login;

ALTER TABLE store.orders
    RENAME COLUMN email TO login;

