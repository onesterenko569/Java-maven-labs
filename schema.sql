CREATE TABLE IF NOT EXISTS employees (
                                         id SERIAL PRIMARY KEY,
                                         type VARCHAR(50) NOT NULL,
    name VARCHAR(150) NOT NULL,
    position VARCHAR(150) NOT NULL,
    department VARCHAR(50) NOT NULL,
    email VARCHAR(150) NOT NULL,
    salary NUMERIC(12, 2) NOT NULL,
    experience_years INTEGER NOT NULL,
    quantity INTEGER NOT NULL DEFAULT 1,
    contract_duration_months INTEGER,
    project_completion_bonus NUMERIC(12, 2),
    annual_bonus NUMERIC(12, 2),
    paid_vacation_days INTEGER,
    team_size INTEGER,
    leadership_allowance NUMERIC(12, 2),
    university_name VARCHAR(200),
    mentorship_duration_weeks INTEGER
    );