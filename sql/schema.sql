CREATE TABLE packages (
    id SERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    duration_days INT NOT NULL,
    price DOUBLE PRECISION NOT NULL
);

CREATE TABLE trainers (
    id SERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    phone VARCHAR(20),
    specialty VARCHAR(100)
);

CREATE TABLE members (
    id SERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    phone VARCHAR(20),
    package_id INT REFERENCES packages(id),
    trainer_id INT REFERENCES trainers(id),
    start_date VARCHAR(20)
);

CREATE TABLE payments (
    id SERIAL PRIMARY KEY,
    member_id INT REFERENCES members(id),
    amount DOUBLE PRECISION NOT NULL,
    payment_date VARCHAR(20)
);
