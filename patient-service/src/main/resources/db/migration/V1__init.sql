CREATE TABLE patients (
  id BIGINT NOT NULL AUTO_INCREMENT,
  first_name VARCHAR(60) NOT NULL,
  last_name  VARCHAR(60) NOT NULL,
  birth_date DATE NOT NULL,
  gender CHAR(1) NOT NULL CHECK (gender IN ('M','F')),
  address VARCHAR(120),
  phone   VARCHAR(30),
  PRIMARY KEY (id)
);

CREATE INDEX idx_patients_last_first ON patients(last_name, first_name);

-- 4 patients de test
INSERT INTO patients (first_name, last_name, birth_date, gender, address, phone) VALUES
('Test','TestNone','1966-12-31','F','1 Brookside St','100-222-3333'),
('Test','TestBorderline','1945-06-24','M','2 High Road','200-333-4444'),
('Test','TestInDanger','2004-06-18','M','3 Club Road','300-444-5555'),
('Test','TestEarlyOnset','2002-06-28','F','4 Valley Dr','400-555-6666');
