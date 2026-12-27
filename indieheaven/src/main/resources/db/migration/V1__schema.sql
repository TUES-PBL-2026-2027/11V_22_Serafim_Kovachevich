CREATE TABLE users (
    id BIGSERIAL PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    email VARCHAR(255) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);
CREATE TABLE developer_profiles (
    id BIGSERIAL PRIMARY KEY,
    user_id BIGINT NOT NULL UNIQUE REFERENCES users(id),
    display_name VARCHAR(100) NOT NULL,
    bio TEXT
);
CREATE TABLE teams (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL UNIQUE,
    description TEXT,
    created_by BIGINT NOT NULL REFERENCES users(id)
);
CREATE TABLE team_members (
    team_id BIGINT NOT NULL REFERENCES teams(id),
    user_id BIGINT NOT NULL REFERENCES users(id),
    role VARCHAR(30) NOT NULL,
    PRIMARY KEY (team_id, user_id)
);
CREATE TABLE games (
    id BIGSERIAL PRIMARY KEY,
    owner_id BIGINT NOT NULL REFERENCES users(id),
    team_id BIGINT REFERENCES teams(id),
    title VARCHAR(150) NOT NULL,
    description TEXT,
    price NUMERIC(8,2) NOT NULL DEFAULT 0 CHECK (price >= 0),
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);
CREATE TABLE game_builds (
    id BIGSERIAL PRIMARY KEY,
    game_id BIGINT NOT NULL REFERENCES games(id),
    version VARCHAR(30) NOT NULL,
    file_url TEXT NOT NULL,
    changelog TEXT,
    uploaded_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    UNIQUE (game_id, version)
);
CREATE TABLE reviews (
    id BIGSERIAL PRIMARY KEY,
    game_id BIGINT NOT NULL REFERENCES games(id),
    user_id BIGINT NOT NULL REFERENCES users(id),
    rating SMALLINT NOT NULL CHECK (rating BETWEEN 1 AND 5),
    body TEXT,
    UNIQUE (game_id, user_id)
);
CREATE TABLE game_favorites (
    user_id BIGINT NOT NULL REFERENCES users(id),
    game_id BIGINT NOT NULL REFERENCES games(id),
    PRIMARY KEY (user_id, game_id)
);
CREATE TABLE competitions (
    id BIGSERIAL PRIMARY KEY,
    organizer_id BIGINT NOT NULL REFERENCES users(id),
    name VARCHAR(100) NOT NULL,
    description TEXT,
    rules TEXT,
    type VARCHAR(30) NOT NULL CHECK (type IN ('GAME_JAM','TOURNAMENT','CHALLENGE')),
    participant_mode VARCHAR(10) NOT NULL CHECK (participant_mode IN ('SOLO','TEAM')),
    submission_type VARCHAR(10) NOT NULL CHECK (submission_type IN ('GAME','SCORE','LINK')),
    evaluation_type VARCHAR(10) NOT NULL CHECK (evaluation_type IN ('JURY','VOTING','MIXED')),
    ranking_type VARCHAR(10) NOT NULL CHECK (ranking_type IN ('POINTS','AVERAGE','BRACKET')),
    start_date TIMESTAMP NOT NULL,
    end_date TIMESTAMP NOT NULL,
    status VARCHAR(20) NOT NULL DEFAULT 'DRAFT' CHECK (status IN ('DRAFT','OPEN','ACTIVE','FINISHED')),
    max_participants INTEGER CHECK (max_participants > 0),
    CHECK (end_date > start_date)
);
CREATE TABLE competition_participants (
    id BIGSERIAL PRIMARY KEY,
    competition_id BIGINT NOT NULL REFERENCES competitions(id),
    user_id BIGINT REFERENCES users(id),
    team_id BIGINT REFERENCES teams(id),
    CHECK ((user_id IS NULL) <> (team_id IS NULL)),
    UNIQUE (competition_id, user_id),
    UNIQUE (competition_id, team_id),
    UNIQUE (id, competition_id)
);
CREATE TABLE competition_jury (
    competition_id BIGINT NOT NULL REFERENCES competitions(id),
    user_id BIGINT NOT NULL REFERENCES users(id),
    PRIMARY KEY (competition_id, user_id)
);
CREATE TABLE voter_weights (
    competition_id BIGINT NOT NULL REFERENCES competitions(id),
    voter_group VARCHAR(20) NOT NULL CHECK (voter_group IN ('JURY','PARTICIPANT')),
    weight NUMERIC(5,2) NOT NULL CHECK (weight > 0),
    PRIMARY KEY (competition_id, voter_group)
);
CREATE TABLE submissions (
    id BIGSERIAL PRIMARY KEY,
    competition_id BIGINT NOT NULL,
    participant_id BIGINT NOT NULL,
    game_id BIGINT REFERENCES games(id),
    score NUMERIC(12,3),
    link TEXT,
    submitted_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (participant_id, competition_id) REFERENCES competition_participants(id, competition_id),
    CHECK (game_id IS NOT NULL OR score IS NOT NULL OR link IS NOT NULL),
    UNIQUE (id, competition_id)
);
CREATE TABLE evaluation_criteria (
    id BIGSERIAL PRIMARY KEY,
    competition_id BIGINT NOT NULL REFERENCES competitions(id),
    name VARCHAR(100) NOT NULL,
    max_score INTEGER NOT NULL CHECK (max_score > 0),
    UNIQUE (competition_id, name),
    UNIQUE (id, competition_id)
);
CREATE TABLE evaluations (
    id BIGSERIAL PRIMARY KEY,
    competition_id BIGINT NOT NULL,
    submission_id BIGINT NOT NULL,
    criterion_id BIGINT NOT NULL,
    evaluator_id BIGINT NOT NULL REFERENCES users(id),
    score NUMERIC(6,2) NOT NULL CHECK (score >= 0),
    FOREIGN KEY (submission_id, competition_id) REFERENCES submissions(id, competition_id),
    FOREIGN KEY (criterion_id, competition_id) REFERENCES evaluation_criteria(id, competition_id),
    UNIQUE (submission_id, criterion_id, evaluator_id)
);
CREATE TABLE tournament_matches (
    id BIGSERIAL PRIMARY KEY,
    competition_id BIGINT NOT NULL REFERENCES competitions(id),
    round INTEGER NOT NULL,
    match_number INTEGER NOT NULL,
    participant1_id BIGINT,
    participant2_id BIGINT,
    winner_id BIGINT,
    FOREIGN KEY (participant1_id, competition_id) REFERENCES competition_participants(id, competition_id),
    FOREIGN KEY (participant2_id, competition_id) REFERENCES competition_participants(id, competition_id),
    FOREIGN KEY (winner_id, competition_id) REFERENCES competition_participants(id, competition_id),
    CHECK (participant1_id <> participant2_id),
    CHECK (winner_id IN (participant1_id, participant2_id)),
    UNIQUE (competition_id, round, match_number)
);