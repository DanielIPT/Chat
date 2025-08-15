CREATE TABLE users (
  id BIGSERIAL PRIMARY KEY,
  username VARCHAR(100) UNIQUE NOT NULL,
  password VARCHAR(255) NOT NULL,
  role VARCHAR(30) NOT NULL
);

CREATE TABLE topics (
  id BIGSERIAL PRIMARY KEY,
  title VARCHAR(200) NOT NULL,
  message TEXT NOT NULL,
  status VARCHAR(20) NOT NULL,
  course VARCHAR(120) NOT NULL,
  created_at TIMESTAMP NOT NULL,
  author_id BIGINT NOT NULL REFERENCES users(id)
);

/* password admin123 (BCrypt) */
INSERT INTO users(username, password, role) VALUES
('admin', '$2a$10$E0nr4wz4lA6cT1bqgB3gvu1b5F.1JtUe7d3Gk9m5l2rS0b5A1bQcu', 'ADMIN');
