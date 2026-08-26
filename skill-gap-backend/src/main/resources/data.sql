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
FROM job_roles jr, skillss
WHERE jr.title = 'Machine Learning Engineer'
  AND s.name IN ('Docker', 'AWS', 'Algorithms', 'Data Structures', 'Communication');
-- ─────────────────────────────────────────────
-- NEW SKILLS NEEDED FOR NEW ROLES
-- ─────────────────────────────────────────────
INSERT IGNORE INTO skills (name, category) VALUES
('Kotlin', 'Programming'),
('Swift', 'Programming'),
('Dart', 'Programming'),
('Go', 'Programming'),
('C#', 'Programming'),
('PHP', 'Programming'),
('Ruby', 'Programming'),
('Spring Security', 'Framework'),
('Spring MVC', 'Framework'),
('Spring Cloud', 'Framework'),
('Hibernate', 'Framework'),
('Django', 'Framework'),
('Flask', 'Framework'),
('FastAPI', 'Framework'),
('Express.js', 'Framework'),
('NestJS', 'Framework'),
('ASP.NET', 'Framework'),
('Next.js', 'Frontend'),
('Vue.js', 'Frontend'),
('React Native', 'Frontend'),
('Flutter', 'Frontend'),
('Bootstrap', 'Frontend'),
('SASS', 'Frontend'),
('Oracle DB', 'Database'),
('SQL Server', 'Database'),
('Cassandra', 'Database'),
('DynamoDB', 'Database'),
('Elasticsearch', 'Database'),
('Firebase', 'Database'),
('SQLite', 'Database'),
('Vector Database', 'Database'),
('Pinecone', 'Database'),
('Azure', 'Cloud'),
('GCP', 'Cloud'),
('Terraform', 'Cloud'),
('Ansible', 'Cloud'),
('Jenkins', 'Cloud'),
('GitHub Actions', 'Cloud'),
('Nginx', 'Cloud'),
('Gradle', 'Tools'),
('Swagger', 'Tools'),
('Jira', 'Tools'),
('Figma', 'Tools'),
('SonarQube', 'Tools'),
('Jupyter', 'Tools'),
('GraphQL', 'Architecture'),
('Kafka', 'Architecture'),
('RabbitMQ', 'Architecture'),
('gRPC', 'Architecture'),
('WebSocket', 'Architecture'),
('JWT', 'Architecture'),
('OAuth', 'Architecture'),
('TDD', 'Architecture'),
('OOP', 'Architecture'),
('MVC', 'Architecture'),
('Deep Learning', 'AI/ML'),
('scikit-learn', 'AI/ML'),
('Keras', 'AI/ML'),
('Matplotlib', 'AI/ML'),
('NLP', 'AI/ML'),
('Computer Vision', 'AI/ML'),
('OpenCV', 'AI/ML'),
('Apache Spark', 'AI/ML'),
('Hadoop', 'AI/ML'),
('Tableau', 'AI/ML'),
('Power BI', 'AI/ML'),
('LangChain', 'AI/ML'),
('Hugging Face', 'AI/ML'),
('Prompt Engineering', 'AI/ML'),
('Android', 'Mobile'),
('iOS', 'Mobile'),
('Flutter', 'Mobile'),
('React Native', 'Mobile'),
('Scrum', 'Methodology'),
('Kanban', 'Methodology'),
('DevOps', 'Methodology'),
('Penetration Testing', 'Security'),
('Network Security', 'Security'),
('OWASP', 'Security'),
('Cryptography', 'Security'),
('Ethical Hacking', 'Security'),
('Burp Suite', 'Security'),
('Wireshark', 'Security'),
('SIEM', 'Security'),
('Vulnerability Assessment', 'Security'),
('Incident Response', 'Security'),
('UI/UX Design', 'Design'),
('Adobe XD', 'Design'),
('Wireframing', 'Design'),
('Prototyping', 'Design'),
('User Research', 'Design'),
('Accessibility', 'Design'),
('Selenium', 'Testing'),
('JUnit', 'Testing'),
('TestNG', 'Testing'),
('Cypress', 'Testing'),
('Jest', 'Testing'),
('Mockito', 'Testing'),
('Playwright', 'Testing'),
('Load Testing', 'Testing'),
('API Testing', 'Testing'),
('Solidity', 'Blockchain'),
('Web3.js', 'Blockchain'),
('Ethereum', 'Blockchain'),
('Smart Contracts', 'Blockchain'),
('Hyperledger', 'Blockchain'),
('Unity', 'Game Development'),
('Unreal Engine', 'Game Development'),
('OpenGL', 'Game Development'),
('Game Physics', 'Game Development'),
('Prometheus', 'Monitoring'),
('Grafana', 'Monitoring'),
('ELK Stack', 'Monitoring'),
('Datadog', 'Monitoring'),
('Leadership', 'Soft Skills'),
('Critical Thinking', 'Soft Skills');


-- ─────────────────────────────────────────────
-- NEW JOB ROLES
-- ─────────────────────────────────────────────
INSERT IGNORE INTO job_roles (title, description, industry, level) VALUES
('Android Developer',         'Builds native Android mobile applications',             'Technology', 'Mid'),
('iOS Developer',             'Builds native iOS applications using Swift',            'Technology', 'Mid'),
('React Native Developer',    'Builds cross-platform mobile apps using React Native',  'Technology', 'Mid'),
('Flutter Developer',         'Builds cross-platform mobile apps using Flutter',       'Technology', 'Mid'),
('Cybersecurity Engineer',    'Protects systems and networks from cyber threats',      'Technology', 'Mid'),
('QA Engineer',               'Ensures software quality through automated testing',    'Technology', 'Mid'),
('UI/UX Designer',            'Designs user interfaces and experiences',               'Technology', 'Mid'),
('Data Engineer',             'Builds and maintains data pipelines',                   'Technology', 'Mid'),
('Blockchain Developer',      'Develops decentralized applications and smart contracts','Technology', 'Senior'),
('Game Developer',            'Builds video games and interactive experiences',        'Technology', 'Mid'),
('Site Reliability Engineer', 'Ensures reliability and scalability of systems',        'Technology', 'Senior'),
('AI Engineer',               'Integrates AI and LLM models into production systems',  'Technology', 'Senior'),
('Database Administrator',    'Manages and optimizes database systems',                'Technology', 'Mid'),
('Technical Lead',            'Leads engineering teams and architecture decisions',    'Technology', 'Senior'),
('Frontend Architect',        'Designs scalable frontend systems and leads teams',     'Technology', 'Senior'),
('Backend Architect',         'Designs scalable backend and microservices architecture','Technology', 'Senior'),
('Prompt Engineer',           'Designs and optimizes prompts for LLMs',               'Technology', 'Mid'),
('MLOps Engineer',            'Manages ML model deployment and lifecycle',             'Technology', 'Senior'),
('Cloud Security Engineer',   'Secures cloud infrastructure and ensures compliance',   'Technology', 'Senior'),
('Embedded Systems Engineer', 'Develops software for embedded hardware and IoT',       'Technology', 'Mid');


-- ─────────────────────────────────────────────
-- JOB SKILLS FOR NEW ROLES
-- ─────────────────────────────────────────────

-- Android Developer
INSERT IGNORE INTO job_skills (job_role_id, skill_id, importance)
SELECT jr.id, s.id, 'REQUIRED' FROM job_roles jr, skills s
WHERE jr.title = 'Android Developer'
AND s.name IN ('Kotlin', 'Java', 'Android', 'REST API', 'Git', 'SQLite', 'OOP');

INSERT IGNORE INTO job_skills (job_role_id, skill_id, importance)
SELECT jr.id, s.id, 'PREFERRED' FROM job_roles jr, skills s
WHERE jr.title = 'Android Developer'
AND s.name IN ('Firebase', 'Jetpack Compose', 'Coroutines',
               'Room Database', 'Retrofit', 'Unit Testing',
               'Design Patterns', 'Agile');

-- iOS Developer
INSERT IGNORE INTO job_skills (job_role_id, skill_id, importance)
SELECT jr.id, s.id, 'REQUIRED' FROM job_roles jr, skills s
WHERE jr.title = 'iOS Developer'
AND s.name IN ('Swift', 'iOS', 'REST API', 'Git', 'OOP');

INSERT IGNORE INTO job_skills (job_role_id, skill_id, importance)
SELECT jr.id, s.id, 'PREFERRED' FROM job_roles jr, skills s
WHERE jr.title = 'iOS Developer'
AND s.name IN ('SwiftUI', 'UIKit', 'Core Data', 'Firebase',
               'Combine', 'Unit Testing', 'Design Patterns', 'Agile');

-- React Native Developer
INSERT IGNORE INTO job_skills (job_role_id, skill_id, importance)
SELECT jr.id, s.id, 'REQUIRED' FROM job_roles jr, skills s
WHERE jr.title = 'React Native Developer'
AND s.name IN ('React Native', 'JavaScript', 'TypeScript', 'React', 'REST API', 'Git');

INSERT IGNORE INTO job_skills (job_role_id, skill_id, importance)
SELECT jr.id, s.id, 'PREFERRED' FROM job_roles jr, skills s
WHERE jr.title = 'React Native Developer'
AND s.name IN ('Android', 'iOS', 'Firebase', 'Redux',
               'GraphQL', 'Jest', 'Agile', 'Communication');

-- Flutter Developer
INSERT IGNORE INTO job_skills (job_role_id, skill_id, importance)
SELECT jr.id, s.id, 'REQUIRED' FROM job_roles jr, skills s
WHERE jr.title = 'Flutter Developer'
AND s.name IN ('Flutter', 'Dart', 'REST API', 'Git', 'OOP');

INSERT IGNORE INTO job_skills (job_role_id, skill_id, importance)
SELECT jr.id, s.id, 'PREFERRED' FROM job_roles jr, skills s
WHERE jr.title = 'Flutter Developer'
AND s.name IN ('Firebase', 'Android', 'iOS', 'SQLite',
               'Design Patterns', 'Agile', 'Communication');

-- Cybersecurity Engineer
INSERT IGNORE INTO job_skills (job_role_id, skill_id, importance)
SELECT jr.id, s.id, 'REQUIRED' FROM job_roles jr, skills s
WHERE jr.title = 'Cybersecurity Engineer'
AND s.name IN ('Network Security', 'Penetration Testing', 'OWASP',
               'Linux', 'Python', 'Ethical Hacking', 'Git');

INSERT IGNORE INTO job_skills (job_role_id, skill_id, importance)
SELECT jr.id, s.id, 'PREFERRED' FROM job_roles jr, skills s
WHERE jr.title = 'Cybersecurity Engineer'
AND s.name IN ('Burp Suite', 'Wireshark', 'SIEM', 'Cryptography',
               'Incident Response', 'Vulnerability Assessment',
               'AWS', 'Docker', 'Communication');

-- QA Engineer
INSERT IGNORE INTO job_skills (job_role_id, skill_id, importance)
SELECT jr.id, s.id, 'REQUIRED' FROM job_roles jr, skills s
WHERE jr.title = 'QA Engineer'
AND s.name IN ('Selenium', 'Java', 'API Testing', 'Git',
               'Postman', 'TDD', 'Agile');

INSERT IGNORE INTO job_skills (job_role_id, skill_id, importance)
SELECT jr.id, s.id, 'PREFERRED' FROM job_roles jr, skills s
WHERE jr.title = 'QA Engineer'
AND s.name IN ('JUnit', 'TestNG', 'Cypress', 'Jest', 'Playwright',
               'Load Testing', 'Mockito', 'CI/CD',
               'Python', 'JavaScript', 'Jira', 'Communication');

-- UI/UX Designer
INSERT IGNORE INTO job_skills (job_role_id, skill_id, importance)
SELECT jr.id, s.id, 'REQUIRED' FROM job_roles jr, skills s
WHERE jr.title = 'UI/UX Designer'
AND s.name IN ('Figma', 'UI/UX Design', 'Wireframing',
               'Prototyping', 'User Research', 'Accessibility');

INSERT IGNORE INTO job_skills (job_role_id, skill_id, importance)
SELECT jr.id, s.id, 'PREFERRED' FROM job_roles jr, skills s
WHERE jr.title = 'UI/UX Designer'
AND s.name IN ('Adobe XD', 'HTML', 'CSS', 'JavaScript',
               'Agile', 'Communication', 'Problem Solving');

-- Data Engineer
INSERT IGNORE INTO job_skills (job_role_id, skill_id, importance)
SELECT jr.id, s.id, 'REQUIRED' FROM job_roles jr, skills s
WHERE jr.title = 'Data Engineer'
AND s.name IN ('Python', 'SQL', 'Apache Spark', 'PostgreSQL', 'Git', 'Kafka');

INSERT IGNORE INTO job_skills (job_role_id, skill_id, importance)
SELECT jr.id, s.id, 'PREFERRED' FROM job_roles jr, skills s
WHERE jr.title = 'Data Engineer'
AND s.name IN ('Hadoop', 'AWS', 'GCP', 'Docker', 'Scala',
               'MongoDB', 'Elasticsearch', 'Tableau', 'Power BI', 'Agile');

-- Blockchain Developer
INSERT IGNORE INTO job_skills (job_role_id, skill_id, importance)
SELECT jr.id, s.id, 'REQUIRED' FROM job_roles jr, skills s
WHERE jr.title = 'Blockchain Developer'
AND s.name IN ('Solidity', 'Ethereum', 'Smart Contracts',
               'Web3.js', 'JavaScript', 'Git');

INSERT IGNORE INTO job_skills (job_role_id, skill_id, importance)
SELECT jr.id, s.id, 'PREFERRED' FROM job_roles jr, skills s
WHERE jr.title = 'Blockchain Developer'
AND s.name IN ('Hyperledger', 'React', 'Node.js', 'Python',
               'Cryptography', 'REST API', 'TypeScript', 'Agile');

-- Game Developer
INSERT IGNORE INTO job_skills (job_role_id, skill_id, importance)
SELECT jr.id, s.id, 'REQUIRED' FROM job_roles jr, skills s
WHERE jr.title = 'Game Developer'
AND s.name IN ('Unity', 'C#', 'C++', 'OOP', 'Git',
               'Game Physics', 'Algorithms');

INSERT IGNORE INTO job_skills (job_role_id, skill_id, importance)
SELECT jr.id, s.id, 'PREFERRED' FROM job_roles jr, skills s
WHERE jr.title = 'Game Developer'
AND s.name IN ('Unreal Engine', 'OpenGL', 'Python',
               'Design Patterns', 'Agile');

-- Site Reliability Engineer
INSERT IGNORE INTO job_skills (job_role_id, skill_id, importance)
SELECT jr.id, s.id, 'REQUIRED' FROM job_roles jr, skills s
WHERE jr.title = 'Site Reliability Engineer'
AND s.name IN ('Linux', 'Docker', 'Kubernetes', 'Python',
               'Prometheus', 'Grafana', 'CI/CD', 'Git');

INSERT IGNORE INTO job_skills (job_role_id, skill_id, importance)
SELECT jr.id, s.id, 'PREFERRED' FROM job_roles jr, skills s
WHERE jr.title = 'Site Reliability Engineer'
AND s.name IN ('AWS', 'Terraform', 'Ansible', 'ELK Stack',
               'Datadog', 'Go', 'Incident Response',
               'System Design', 'Microservices', 'Agile');

-- AI Engineer
INSERT IGNORE INTO job_skills (job_role_id, skill_id, importance)
SELECT jr.id, s.id, 'REQUIRED' FROM job_roles jr, skills s
WHERE jr.title = 'AI Engineer'
AND s.name IN ('Python', 'Machine Learning', 'Deep Learning',
               'TensorFlow', 'PyTorch', 'REST API', 'Git', 'LangChain');

INSERT IGNORE INTO job_skills (job_role_id, skill_id, importance)
SELECT jr.id, s.id, 'PREFERRED' FROM job_roles jr, skills s
WHERE jr.title = 'AI Engineer'
AND s.name IN ('NLP', 'Computer Vision', 'Docker', 'AWS',
               'Kubernetes', 'FastAPI', 'Hugging Face',
               'Vector Database', 'System Design', 'Communication');

-- Database Administrator
INSERT IGNORE INTO job_skills (job_role_id, skill_id, importance)
SELECT jr.id, s.id, 'REQUIRED' FROM job_roles jr, skills s
WHERE jr.title = 'Database Administrator'
AND s.name IN ('MySQL', 'PostgreSQL', 'SQL', 'Oracle DB', 'Linux', 'Git');

INSERT IGNORE INTO job_skills (job_role_id, skill_id, importance)
SELECT jr.id, s.id, 'PREFERRED' FROM job_roles jr, skills s
WHERE jr.title = 'Database Administrator'
AND s.name IN ('MongoDB', 'Redis', 'SQL Server', 'Cassandra',
               'Docker', 'Python', 'AWS', 'Agile');

-- Technical Lead
INSERT IGNORE INTO job_skills (job_role_id, skill_id, importance)
SELECT jr.id, s.id, 'REQUIRED' FROM job_roles jr, skills s
WHERE jr.title = 'Technical Lead'
AND s.name IN ('System Design', 'Microservices', 'REST API',
               'Git', 'Agile', 'Leadership',
               'Communication', 'Design Patterns', 'CI/CD');

INSERT IGNORE INTO job_skills (job_role_id, skill_id, importance)
SELECT jr.id, s.id, 'PREFERRED' FROM job_roles jr, skills s
WHERE jr.title = 'Technical Lead'
AND s.name IN ('Java', 'Python', 'JavaScript', 'Docker',
               'Kubernetes', 'AWS', 'Problem Solving', 'Critical Thinking');

-- Frontend Architect
INSERT IGNORE INTO job_skills (job_role_id, skill_id, importance)
SELECT jr.id, s.id, 'REQUIRED' FROM job_roles jr, skills s
WHERE jr.title = 'Frontend Architect'
AND s.name IN ('JavaScript', 'TypeScript', 'React', 'System Design',
               'Design Patterns', 'Git', 'Leadership', 'CSS');

INSERT IGNORE INTO job_skills (job_role_id, skill_id, importance)
SELECT jr.id, s.id, 'PREFERRED' FROM job_roles jr, skills s
WHERE jr.title = 'Frontend Architect'
AND s.name IN ('Next.js', 'Vue.js', 'Angular', 'Webpack',
               'Accessibility', 'CI/CD', 'Communication', 'Agile');

-- Backend Architect
INSERT IGNORE INTO job_skills (job_role_id, skill_id, importance)
SELECT jr.id, s.id, 'REQUIRED' FROM job_roles jr, skills s
WHERE jr.title = 'Backend Architect'
AND s.name IN ('System Design', 'Microservices', 'REST API',
               'Kafka', 'Docker', 'Kubernetes', 'Git',
               'Leadership', 'Design Patterns');

INSERT IGNORE INTO job_skills (job_role_id, skill_id, importance)
SELECT jr.id, s.id, 'PREFERRED' FROM job_roles jr, skills s
WHERE jr.title = 'Backend Architect'
AND s.name IN ('Java', 'Python', 'Go', 'AWS', 'PostgreSQL',
               'Redis', 'gRPC', 'CI/CD', 'Communication');

-- Prompt Engineer
INSERT IGNORE INTO job_skills (job_role_id, skill_id, importance)
SELECT jr.id, s.id, 'REQUIRED' FROM job_roles jr, skills s
WHERE jr.title = 'Prompt Engineer'
AND s.name IN ('Prompt Engineering', 'Python', 'LangChain',
               'NLP', 'REST API', 'Git');

INSERT IGNORE INTO job_skills (job_role_id, skill_id, importance)
SELECT jr.id, s.id, 'PREFERRED' FROM job_roles jr, skills s
WHERE jr.title = 'Prompt Engineer'
AND s.name IN ('Hugging Face', 'Machine Learning', 'FastAPI',
               'Vector Database', 'JavaScript',
               'Communication', 'Critical Thinking', 'Docker');

-- MLOps Engineer
INSERT IGNORE INTO job_skills (job_role_id, skill_id, importance)
SELECT jr.id, s.id, 'REQUIRED' FROM job_roles jr, skills s
WHERE jr.title = 'MLOps Engineer'
AND s.name IN ('Python', 'Docker', 'Kubernetes', 'Machine Learning',
               'CI/CD', 'Git', 'Linux', 'AWS');

INSERT IGNORE INTO job_skills (job_role_id, skill_id, importance)
SELECT jr.id, s.id, 'PREFERRED' FROM job_roles jr, skills s
WHERE jr.title = 'MLOps Engineer'
AND s.name IN ('TensorFlow', 'PyTorch', 'Prometheus', 'Grafana',
               'Terraform', 'FastAPI', 'GCP', 'Azure', 'Agile');

-- Cloud Security Engineer
INSERT IGNORE INTO job_skills (job_role_id, skill_id, importance)
SELECT jr.id, s.id, 'REQUIRED' FROM job_roles jr, skills s
WHERE jr.title = 'Cloud Security Engineer'
AND s.name IN ('AWS', 'Azure', 'Network Security', 'Linux',
               'Python', 'Docker', 'OWASP', 'Git');

INSERT IGNORE INTO job_skills (job_role_id, skill_id, importance)
SELECT jr.id, s.id, 'PREFERRED' FROM job_roles jr, skills s
WHERE jr.title = 'Cloud Security Engineer'
AND s.name IN ('Kubernetes', 'Terraform', 'SIEM', 'Cryptography',
               'Incident Response', 'Vulnerability Assessment',
               'GCP', 'Communication', 'Compliance');

-- Embedded Systems Engineer
INSERT IGNORE INTO job_skills (job_role_id, skill_id, importance)
SELECT jr.id, s.id, 'REQUIRED' FROM job_roles jr, skills s
WHERE jr.title = 'Embedded Systems Engineer'
AND s.name IN ('C++', 'C#', 'Linux', 'Git',
               'OOP', 'Algorithms', 'Data Structures');

INSERT IGNORE INTO job_skills (job_role_id, skill_id, importance)
SELECT jr.id, s.id, 'PREFERRED' FROM job_roles jr, skills s
WHERE jr.title = 'Embedded Systems Engineer'
AND s.name IN ('Python', 'Assembly', 'Communication',
               'Problem Solving', 'Agile');

  