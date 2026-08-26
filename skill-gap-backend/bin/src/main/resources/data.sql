-- Seed Skills
INSERT IGNORE INTO skills (name, category) VALUES
('Java', 'Programming'),
('Python', 'Programming'),
('JavaScript', 'Programming'),
('TypeScript', 'Programming'),
('SQL', 'Database'),
('Spring Boot', 'Framework'),
('React', 'Frontend'),
('Angular', 'Frontend'),
('Node.js', 'Backend'),
('REST API', 'Architecture'),
('Microservices', 'Architecture'),
('Docker', 'DevOps'),
('Kubernetes', 'DevOps'),
('AWS', 'Cloud'),
('Git', 'Tools'),
('Machine Learning', 'AI/ML'),
('TensorFlow', 'AI/ML'),
('PyTorch', 'AI/ML'),
('Data Analysis', 'Data Science'),
('Pandas', 'Data Science'),
('NumPy', 'Data Science'),
('MongoDB', 'Database'),
('PostgreSQL', 'Database'),
('Redis', 'Database'),
('HTML', 'Frontend'),
('CSS', 'Frontend'),
('Tailwind CSS', 'Frontend'),
('CI/CD', 'DevOps'),
('Agile', 'Methodology'),
('System Design', 'Architecture'),
('Data Structures', 'Computer Science'),
('Algorithms', 'Computer Science'),
('Communication', 'Soft Skills'),
('Problem Solving', 'Soft Skills'),
('Team Collaboration', 'Soft Skills');

-- Seed Job Roles
INSERT IGNORE INTO job_roles (title, description, industry, level) VALUES
('Frontend Developer', 'Builds user interfaces for web applications', 'Technology', 'Mid'),
('Backend Developer', 'Develops server-side logic and APIs', 'Technology', 'Mid'),
('Full Stack Developer', 'Works on both frontend and backend', 'Technology', 'Mid'),
('Data Scientist', 'Analyzes data and builds ML models', 'Technology', 'Mid'),
('DevOps Engineer', 'Manages CI/CD pipelines and infrastructure', 'Technology', 'Mid'),
('Machine Learning Engineer', 'Designs and deploys ML systems', 'Technology', 'Senior'),
('Mobile Developer', 'Builds mobile applications', 'Technology', 'Mid'),
('Cloud Architect', 'Designs cloud infrastructure', 'Technology', 'Senior');

-- Seed Job-Skills mapping for Frontend Developer
INSERT IGNORE INTO job_skills (job_role_id, skill_id, importance)
SELECT jr.id, s.id, 'REQUIRED'
FROM job_roles jr, skills s
WHERE jr.title = 'Frontend Developer'
  AND s.name IN ('HTML', 'CSS', 'JavaScript', 'React', 'TypeScript', 'Git', 'REST API');

INSERT IGNORE INTO job_skills (job_role_id, skill_id, importance)
SELECT jr.id, s.id, 'PREFERRED'
FROM job_roles jr, skills s
WHERE jr.title = 'Frontend Developer'
  AND s.name IN ('Tailwind CSS', 'Angular', 'Agile', 'Communication');

-- Seed Job-Skills for Backend Developer
INSERT IGNORE INTO job_skills (job_role_id, skill_id, importance)
SELECT jr.id, s.id, 'REQUIRED'
FROM job_roles jr, skills s
WHERE jr.title = 'Backend Developer'
  AND s.name IN ('Java', 'Spring Boot', 'SQL', 'REST API', 'Git', 'Microservices', 'PostgreSQL');

INSERT IGNORE INTO job_skills (job_role_id, skill_id, importance)
SELECT jr.id, s.id, 'PREFERRED'
FROM job_roles jr, skills s
WHERE jr.title = 'Backend Developer'
  AND s.name IN ('Docker', 'Redis', 'MongoDB', 'Agile', 'System Design');

-- Seed Job-Skills for Full Stack Developer
INSERT IGNORE INTO job_skills (job_role_id, skill_id, importance)
SELECT jr.id, s.id, 'REQUIRED'
FROM job_roles jr, skills s
WHERE jr.title = 'Full Stack Developer'
  AND s.name IN ('JavaScript', 'React', 'Node.js', 'SQL', 'REST API', 'Git', 'HTML', 'CSS');

INSERT IGNORE INTO job_skills (job_role_id, skill_id, importance)
SELECT jr.id, s.id, 'PREFERRED'
FROM job_roles jr, skills s
WHERE jr.title = 'Full Stack Developer'
  AND s.name IN ('TypeScript', 'Docker', 'MongoDB', 'System Design', 'Agile');

-- Seed Job-Skills for Data Scientist
INSERT IGNORE INTO job_skills (job_role_id, skill_id, importance)
SELECT jr.id, s.id, 'REQUIRED'
FROM job_roles jr, skills s
WHERE jr.title = 'Data Scientist'
  AND s.name IN ('Python', 'Machine Learning', 'Data Analysis', 'Pandas', 'NumPy', 'SQL', 'Statistics');

INSERT IGNORE INTO job_skills (job_role_id, skill_id, importance)
SELECT jr.id, s.id, 'PREFERRED'
FROM job_roles jr, skills s
WHERE jr.title = 'Data Scientist'
  AND s.name IN ('TensorFlow', 'PyTorch', 'Git', 'Communication', 'Problem Solving');

-- Seed Job-Skills for DevOps Engineer
INSERT IGNORE INTO job_skills (job_role_id, skill_id, importance)
SELECT jr.id, s.id, 'REQUIRED'
FROM job_roles jr, skills s
WHERE jr.title = 'DevOps Engineer'
  AND s.name IN ('Docker', 'Kubernetes', 'AWS', 'CI/CD', 'Git', 'Linux');

INSERT IGNORE INTO job_skills (job_role_id, skill_id, importance)
SELECT jr.id, s.id, 'PREFERRED'
FROM job_roles jr, skills s
WHERE jr.title = 'DevOps Engineer'
  AND s.name IN ('Python', 'Microservices', 'Agile', 'Communication');

-- Seed Job-Skills for ML Engineer
INSERT IGNORE INTO job_skills (job_role_id, skill_id, importance)
SELECT jr.id, s.id, 'REQUIRED'
FROM job_roles jr, skills s
WHERE jr.title = 'Machine Learning Engineer'
  AND s.name IN ('Python', 'Machine Learning', 'TensorFlow', 'PyTorch', 'Data Analysis', 'Git');

INSERT IGNORE INTO job_skills (job_role_id, skill_id, importance)
SELECT jr.id, s.id, 'PREFERRED'
FROM job_roles jr, skills s
WHERE jr.title = 'Machine Learning Engineer'
  AND s.name IN ('Docker', 'AWS', 'Algorithms', 'Data Structures', 'Communication');
