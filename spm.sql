CREATE TABLE voters (
    voter_id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE,
    phone VARCHAR(15),
    password_hash VARCHAR(255),
    aadhaar_number VARCHAR(20) UNIQUE,
    constituency_id INT,
    is_verified BOOLEAN DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
CREATE TABLE admins (
    admin_id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100),
    email VARCHAR(100) UNIQUE,
    password_hash VARCHAR(255),
    role VARCHAR(50)
);
CREATE TABLE elections (
    election_id INT PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(150),
    description TEXT,
    start_date DATETIME,
    end_date DATETIME,
    status VARCHAR(50) DEFAULT 'upcoming'
);
CREATE TABLE constituencies (
    constituency_id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100),
    state VARCHAR(100)
);
CREATE TABLE candidates (
    candidate_id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100),
    party VARCHAR(100),
    election_id INT,
    constituency_id INT,
    photo VARCHAR(255),
    FOREIGN KEY (election_id) REFERENCES elections(election_id),
    FOREIGN KEY (constituency_id) REFERENCES constituencies(constituency_id)
);
CREATE TABLE votes (
    vote_id INT PRIMARY KEY AUTO_INCREMENT,
    voter_id INT,
    candidate_id INT,
    election_id INT,
    vote_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    UNIQUE(voter_id, election_id),
    FOREIGN KEY (voter_id) REFERENCES voters(voter_id),
    FOREIGN KEY (candidate_id) REFERENCES candidates(candidate_id),
    FOREIGN KEY (election_id) REFERENCES elections(election_id)
);
SELECT c.name, COUNT(v.vote_id) AS total_votes
FROM candidates c
LEFT JOIN votes v ON c.candidate_id = v.candidate_id
GROUP BY c.name
ORDER BY total_votes DESC;



