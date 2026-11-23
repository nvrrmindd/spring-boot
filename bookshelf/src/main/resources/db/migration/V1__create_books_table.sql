CREATE TABLE books (
    id             BIGSERIAL    PRIMARY KEY,
    title          VARCHAR(200) NOT NULL,
    author         VARCHAR(100) NOT NULL,
    published_year INTEGER      NOT NULL,
    pages          INTEGER      NOT NULL
);
