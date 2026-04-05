CREATE TABLE store.product_types
(
    id          UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    name        VARCHAR(200) NOT NULL UNIQUE,
    description TEXT
);

CREATE TABLE store.product_category
(
    id          UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    name        VARCHAR(200) NOT NULL UNIQUE,
    description TEXT
);

CREATE TABLE store.users
(
    id         UUID PRIMARY KEY         DEFAULT uuid_generate_v4(),
    email      VARCHAR(50) NOT NULL UNIQUE,
    last_name  VARCHAR(50),
    first_name VARCHAR(50),
    phone      VARCHAR(15),
    role       VARCHAR     NOT NULL CHECK (role IN ('admin', 'worker', 'user')),
    created_at TIMESTAMP WITH TIME ZONE DEFAULT NOW(),
    updated_at TIMESTAMP WITH TIME ZONE DEFAULT NOW()
);

CREATE TABLE store.products
(
    id                  UUID PRIMARY KEY         DEFAULT uuid_generate_v4(),
    name                VARCHAR(300)   NOT NULL UNIQUE,
    description         TEXT,
    price               NUMERIC(10, 2) NOT NULL,
    stock_quantity      INTEGER        NOT NULL  DEFAULT 0 CHECK (stock_quantity >= 0),
    product_type_id     UUID           NOT NULL REFERENCES store.product_types (id) ON DELETE RESTRICT,
    product_category_id UUID           NOT NULL REFERENCES store.product_category (id) ON DELETE RESTRICT,
    created_at          TIMESTAMP WITH TIME ZONE DEFAULT NOW(),
    updated_at          TIMESTAMP WITH TIME ZONE DEFAULT NOW()
);

CREATE TABLE store.products_assets
(
    id         UUID PRIMARY KEY         DEFAULT uuid_generate_v4(),
    product_id UUID    NOT NULL REFERENCES store.products (id) ON DELETE RESTRICT,
    assets_name TEXT    NOT NULL,
    position   INTEGER NOT NULL,
    created_at TIMESTAMP WITH TIME ZONE DEFAULT NOW()
);

CREATE TABLE store.basket_items
(
    id         UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    user_id    UUID    NOT NULL REFERENCES store.users (id) ON DELETE CASCADE,
    product_id UUID    NOT NULL REFERENCES store.products (id) ON DELETE RESTRICT,
    quantity   INTEGER NOT NULL CHECK (quantity > 0),
    UNIQUE (user_id, product_id)
);

CREATE TABLE store.promo_codes
(
    id               UUID PRIMARY KEY         DEFAULT uuid_generate_v4(),
    code             VARCHAR(50) NOT NULL UNIQUE,
    discount_percent INTEGER CHECK (discount_percent BETWEEN 0 AND 100),
    max_uses         INTEGER,
    valid_from       TIMESTAMP WITH TIME ZONE,
    valid_to         TIMESTAMP WITH TIME ZONE,
    is_active        BOOLEAN                  DEFAULT true,
    created_at       TIMESTAMP WITH TIME ZONE DEFAULT NOW()
);

CREATE TABLE store.orders
(
    id               UUID PRIMARY KEY         DEFAULT uuid_generate_v4(),
    order_number     VARCHAR(18)   NOT NULL,
    email            VARCHAR(50)   NOT NULL,
    last_name        VARCHAR(50)   NOT NULL,
    first_name       VARCHAR(50)   NOT NULL,
    phone            VARCHAR(15),
    promo_code_id    UUID          REFERENCES store.promo_codes (id) ON DELETE SET NULL,
    status           VARCHAR(20)   NOT NULL,
    shipping_address VARCHAR(1000) NOT NULL,
    comment          VARCHAR(1000),
    created_at       TIMESTAMP WITH TIME ZONE DEFAULT NOW(),
    updated_at       TIMESTAMP WITH TIME ZONE DEFAULT NOW()
);

CREATE TABLE store.order_items
(
    id          UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    order_id    UUID           NOT NULL REFERENCES store.orders (id) ON DELETE CASCADE,
    product_id  UUID           NOT NULL REFERENCES store.products (id) ON DELETE RESTRICT,
    quantity    INTEGER        NOT NULL CHECK (quantity > 0),
    price_total NUMERIC(10, 2) NOT NULL
);