-- init-db.sql

CREATE TABLE IF NOT EXISTS locator (
                                       id SERIAL PRIMARY KEY,
                                       class_name VARCHAR(255) NOT NULL,
                                       method_name VARCHAR(255) NOT NULL,
                                       locator TEXT NOT NULL,
                                       type VARCHAR(50),
                                       created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS healing_result (
                                              id SERIAL PRIMARY KEY,
                                              locator_id INTEGER NOT NULL REFERENCES locator(id) ON DELETE CASCADE,
                                              healed_locator TEXT,
                                              score DOUBLE PRECISION,
                                              created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
