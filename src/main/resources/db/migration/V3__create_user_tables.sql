CREATE TABLE users (
                       id BIGSERIAL PRIMARY KEY,
                       created_at TIMESTAMPTZ NOT NULL,
                       last_active_at TIMESTAMPTZ,
                       deleted_at TIMESTAMPTZ
);

CREATE TABLE user_identities (
                                 id BIGSERIAL PRIMARY KEY,
                                 user_id BIGINT NOT NULL REFERENCES users(id),
                                 provider VARCHAR(20) NOT NULL,
                                 provider_user_id VARCHAR(255) NOT NULL,
                                 display_name VARCHAR(255),
                                 created_at TIMESTAMPTZ NOT NULL,
                                 UNIQUE (provider, provider_user_id)
);

CREATE INDEX idx_user_identities_user_id ON user_identities (user_id);

CREATE TABLE user_profiles (
                               id BIGSERIAL PRIMARY KEY,
                               user_id BIGINT NOT NULL UNIQUE REFERENCES users(id),
                               skills_text TEXT NOT NULL,
                               experience_level VARCHAR(50),
                               updated_at TIMESTAMPTZ NOT NULL
);

CREATE TABLE user_search_preferences (
                                         id BIGSERIAL PRIMARY KEY,
                                         user_id BIGINT NOT NULL REFERENCES users(id),
                                         city VARCHAR(255) NOT NULL,
                                         radius_km INT,
                                         remote_ok BOOLEAN NOT NULL DEFAULT FALSE,
                                         active BOOLEAN NOT NULL DEFAULT TRUE,
                                         created_at TIMESTAMPTZ NOT NULL
);

CREATE INDEX idx_user_search_preferences_user_id ON user_search_preferences (user_id);
CREATE INDEX idx_user_search_preferences_city ON user_search_preferences (city);

CREATE TABLE job_matches (
                             id BIGSERIAL PRIMARY KEY,
                             user_id BIGINT NOT NULL REFERENCES users(id),
                             job_id BIGINT NOT NULL REFERENCES jobs(id),
                             similarity_score DOUBLE PRECISION,
                             sent_at TIMESTAMPTZ NOT NULL,
                             UNIQUE (user_id, job_id)
);

CREATE INDEX idx_job_matches_user_id ON job_matches (user_id);