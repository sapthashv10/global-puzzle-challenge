CREATE TABLE users (
  id BIGSERIAL PRIMARY KEY, username VARCHAR(50) UNIQUE NOT NULL,
  email VARCHAR(120) UNIQUE NOT NULL, password_hash VARCHAR(255) NOT NULL,
  role VARCHAR(20) NOT NULL DEFAULT 'USER', total_points INTEGER NOT NULL DEFAULT 0,
  created_at TIMESTAMP
);
CREATE TABLE puzzles (
  id BIGSERIAL PRIMARY KEY, title VARCHAR(255) NOT NULL, category VARCHAR(30) NOT NULL,
  difficulty VARCHAR(20) NOT NULL, prompt VARCHAR(3000) NOT NULL,
  answer VARCHAR(1000) NOT NULL, base_points INTEGER NOT NULL DEFAULT 100, active BOOLEAN NOT NULL DEFAULT TRUE
);
CREATE TABLE game_sessions (
  id BIGSERIAL PRIMARY KEY, user_id BIGINT NOT NULL REFERENCES users(id),
  puzzle_id BIGINT NOT NULL REFERENCES puzzles(id), correct BOOLEAN NOT NULL,
  score INTEGER NOT NULL, duration_seconds BIGINT NOT NULL, played_at TIMESTAMP
);
CREATE TABLE achievements (
  id BIGSERIAL PRIMARY KEY, code VARCHAR(100) UNIQUE NOT NULL, name VARCHAR(255) NOT NULL,
  description VARCHAR(500), points_reward INTEGER NOT NULL
);
CREATE TABLE user_achievements (
  id BIGSERIAL PRIMARY KEY, user_id BIGINT NOT NULL REFERENCES users(id),
  achievement_id BIGINT NOT NULL REFERENCES achievements(id), earned_at TIMESTAMP,
  UNIQUE(user_id,achievement_id)
);
CREATE TABLE daily_challenges (
  id BIGSERIAL PRIMARY KEY, puzzle_id BIGINT NOT NULL REFERENCES puzzles(id),
  challenge_date DATE UNIQUE NOT NULL, bonus_points INTEGER NOT NULL DEFAULT 50
);
CREATE TABLE daily_challenge_attempts (
  id BIGSERIAL PRIMARY KEY, user_id BIGINT NOT NULL REFERENCES users(id),
  challenge_id BIGINT NOT NULL REFERENCES daily_challenges(id), correct BOOLEAN NOT NULL,
  score INTEGER NOT NULL, attempted_at TIMESTAMP
);
