CREATE TABLE IF NOT EXISTS phones (
    id              SERIAL PRIMARY KEY,
    type            VARCHAR(30) NOT NULL,
    brand           VARCHAR(100) NOT NULL,
    model           VARCHAR(100) NOT NULL,
    price           NUMERIC(12, 2) NOT NULL,
    memory_gb       INTEGER NOT NULL,
    color           VARCHAR(20) NOT NULL,
    year            INTEGER NOT NULL,
    quantity        INTEGER NOT NULL,
    os              VARCHAR(50),
    cameras         INTEGER,
    buttons         INTEGER,
    has_radio       BOOLEAN,
    screen_inches   NUMERIC(4, 1),
    has_stylus      BOOLEAN,
    refresh_rate_hz INTEGER,
    has_cooler      BOOLEAN
);