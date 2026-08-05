CREATE TABLE jobs (
                      id BIGSERIAL PRIMARY KEY,
                      ref_number VARCHAR(255) NOT NULL UNIQUE,
                      title VARCHAR(500) NOT NULL,
                      company VARCHAR(255),
                      city VARCHAR(255),
                      postal_code VARCHAR(20),
                      region VARCHAR(100),
                      latitude DOUBLE PRECISION,
                      longitude DOUBLE PRECISION,
                      main_profession VARCHAR(255),
                      related_professions TEXT[],
                      remote_possible BOOLEAN,
                      full_time BOOLEAN,
                      salary_from NUMERIC(10, 2),
                      salary_to NUMERIC(10, 2),
                      first_published DATE,
                      description TEXT,
                      created_at TIMESTAMPTZ NOT NULL
);

CREATE INDEX idx_jobs_city ON jobs (city);