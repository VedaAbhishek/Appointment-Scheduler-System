-- ===========================================================
-- EXTENSIONS
-- ===========================================================
CREATE EXTENSION IF NOT EXISTS "uuid-ossp";
CREATE EXTENSION IF NOT EXISTS "pgcrypto";


-- ===========================================================
-- ROLES (STATIC)
-- ===========================================================
CREATE TABLE Roles (
    role_id INT PRIMARY KEY,
    role_name VARCHAR(50) UNIQUE NOT NULL
);

INSERT INTO Roles (role_id, role_name) VALUES
(1, 'Instructor'),
(2, 'TA'),
(3, 'Student'),
(4, 'Admin');


-- ===========================================================
-- USERS
-- ===========================================================
CREATE TABLE Users (
    user_id SERIAL PRIMARY KEY,
    email VARCHAR(255) UNIQUE NOT NULL,
    password_hash VARCHAR(255) NOT NULL,
    first_name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100) NOT NULL,

    role_id INT NOT NULL,
    signup_status VARCHAR(20)
        CHECK (signup_status IN ('pending', 'approved', 'rejected'))
        DEFAULT 'pending',

    -- Instructor course info (NULL for TA/Student/Admin)
    course_name VARCHAR(200),
    course_code VARCHAR(50),

    created_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,

    FOREIGN KEY (role_id) REFERENCES Roles(role_id)
);

CREATE INDEX idx_users_email ON Users(email);
CREATE INDEX idx_users_role ON Users(role_id);


-- ===========================================================
-- STUDENT ↔ INSTRUCTOR RELATIONSHIP (MANY-TO-MANY)
-- ===========================================================
CREATE TABLE Student_Instructors (
    id SERIAL PRIMARY KEY,
    student_id INT NOT NULL,
    instructor_id INT NOT NULL,

    status VARCHAR(20)
        CHECK (status IN ('pending', 'approved', 'rejected'))
        DEFAULT 'pending',

    created_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,

    FOREIGN KEY (student_id) REFERENCES Users(user_id) ON DELETE CASCADE,
    FOREIGN KEY (instructor_id) REFERENCES Users(user_id) ON DELETE CASCADE,

    UNIQUE (student_id, instructor_id)
);


-- ===========================================================
-- TA ↔ INSTRUCTOR RELATIONSHIP (ONE INSTRUCTOR PER TA)
-- ===========================================================
CREATE TABLE TA_Instructors (
    id SERIAL PRIMARY KEY,
    ta_id INT NOT NULL,
    instructor_id INT NOT NULL,

    status VARCHAR(20)
        CHECK (status IN ('pending', 'approved', 'rejected'))
        DEFAULT 'pending',

    created_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,

    FOREIGN KEY (ta_id) REFERENCES Users(user_id) ON DELETE CASCADE,
    FOREIGN KEY (instructor_id) REFERENCES Users(user_id) ON DELETE CASCADE,

    UNIQUE (ta_id)
);


-- ===========================================================
-- GROUPS (PERSISTENT PROJECT / STUDENT GROUPS)
-- ===========================================================
CREATE TABLE Groups (
    group_id SERIAL PRIMARY KEY,
    instructor_id INT NOT NULL,
    group_name VARCHAR(100) NOT NULL,
    max_members INT NOT NULL DEFAULT 4,

    created_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,

    FOREIGN KEY (instructor_id) REFERENCES Users(user_id) ON DELETE CASCADE
);

CREATE INDEX idx_groups_instructor ON Groups(instructor_id);


-- ===========================================================
-- GROUP MEMBERS
-- ===========================================================
CREATE TABLE Group_Members (
    member_id SERIAL PRIMARY KEY,
    group_id INT NOT NULL,
    user_id INT NOT NULL,
    joined_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,

    FOREIGN KEY (group_id) REFERENCES Groups(group_id) ON DELETE CASCADE,
    FOREIGN KEY (user_id) REFERENCES Users(user_id) ON DELETE CASCADE,

    UNIQUE (group_id, user_id)
);

CREATE INDEX idx_group_members_group ON Group_Members(group_id);
CREATE INDEX idx_group_members_user ON Group_Members(user_id);


-- ===========================================================
-- INDIVIDUAL APPOINTMENT SLOTS
-- ===========================================================
CREATE TABLE Individual_Appointments (
    appointment_id SERIAL PRIMARY KEY,
    instructor_id INT NOT NULL,

    appointment_date DATE NOT NULL,
    start_time TIME NOT NULL,
    end_time TIME NOT NULL,

    location VARCHAR(255),
    description TEXT,

    status VARCHAR(20)
        CHECK (status IN ('available', 'booked', 'cancelled', 'completed'))
        DEFAULT 'available',

    created_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,

    FOREIGN KEY (instructor_id) REFERENCES Users(user_id) ON DELETE CASCADE
);

CREATE INDEX idx_individual_instructor ON Individual_Appointments(instructor_id);
CREATE INDEX idx_individual_date ON Individual_Appointments(appointment_date);


-- ===========================================================
-- GROUP APPOINTMENT SLOTS (GROUP MEETINGS)
-- ===========================================================
CREATE TABLE Group_Appointments (
    group_appointment_id SERIAL PRIMARY KEY,
    instructor_id INT NOT NULL,

    appointment_date DATE NOT NULL,
    start_time TIME NOT NULL,
    end_time TIME NOT NULL,

    description TEXT,

    created_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,

    FOREIGN KEY (instructor_id) REFERENCES Users(user_id) ON DELETE CASCADE
);

CREATE INDEX idx_group_appt_instructor ON Group_Appointments(instructor_id);
CREATE INDEX idx_group_appt_date ON Group_Appointments(appointment_date);


-- ===========================================================
-- BOOKED APPOINTMENTS (UNIFIED BOOKING TABLE)
-- ===========================================================
CREATE TABLE Booked_Appointments (
    booking_id SERIAL PRIMARY KEY,

    individual_appointment_id INT,
    group_appointment_id INT,

    student_id INT,   -- for individual bookings
    group_id INT,     -- for group bookings

    booking_type VARCHAR(20)
        CHECK (booking_type IN ('individual', 'group'))
        DEFAULT 'individual',

    booked_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,
    status VARCHAR(20)
        CHECK (status IN ('confirmed', 'cancelled', 'completed', 'no_show'))
        DEFAULT 'confirmed',

    notes TEXT,
    cancelled_at TIMESTAMPTZ,
    cancellation_reason TEXT,

    FOREIGN KEY (individual_appointment_id)
        REFERENCES Individual_Appointments(appointment_id) ON DELETE CASCADE,

    FOREIGN KEY (group_appointment_id)
        REFERENCES Group_Appointments(group_appointment_id) ON DELETE CASCADE,

    FOREIGN KEY (student_id)
        REFERENCES Users(user_id) ON DELETE CASCADE,

    FOREIGN KEY (group_id)
        REFERENCES Groups(group_id) ON DELETE SET NULL
);

CREATE INDEX idx_booking_individual ON Booked_Appointments(individual_appointment_id);
CREATE INDEX idx_booking_group ON Booked_Appointments(group_appointment_id);
CREATE INDEX idx_booking_student ON Booked_Appointments(student_id);
CREATE INDEX idx_booking_group_id ON Booked_Appointments(group_id);
