# MySQL Database Design - Hospital Management System

## Database Name
`hospital_db`

## Tables

### 1. doctors
| Column | Type | Constraints |
| :--- | :--- | :--- |
| doctor_id | INT | PRIMARY KEY, AUTO_INCREMENT |
| name | VARCHAR(100) | NOT NULL |
| specialization | VARCHAR(100) | NOT NULL |
| email | VARCHAR(100) | UNIQUE, NOT NULL |
| phone | VARCHAR(15) | NOT NULL |
| password | VARCHAR(255) | NOT NULL |

### 2. patients
| Column | Type | Constraints |
| :--- | :--- | :--- |
| patient_id | INT | PRIMARY KEY, AUTO_INCREMENT |
| name | VARCHAR(100) | NOT NULL |
| age | INT | NOT NULL |
| gender | VARCHAR(10) | NOT NULL |
| email | VARCHAR(100) | UNIQUE, NOT NULL |
| phone | VARCHAR(15) | NOT NULL |
| password | VARCHAR(255) | NOT NULL |

### 3. admins
| Column | Type | Constraints |
| :--- | :--- | :--- |
| admin_id | INT | PRIMARY KEY, AUTO_INCREMENT |
| username | VARCHAR(50) | UNIQUE, NOT NULL |
| password | VARCHAR(255) | NOT NULL |

### 4. appointments
| Column | Type | Constraints |
| :--- | :--- | :--- |
| appointment_id | INT | PRIMARY KEY, AUTO_INCREMENT |
| doctor_id | INT | FOREIGN KEY -> doctors(doctor_id) |
| patient_id | INT | FOREIGN KEY -> patients(patient_id) |
| appointment_date | DATE | NOT NULL |
| status | VARCHAR(20) | DEFAULT 'BOOKED' |

### 5. prescriptions
| Column | Type | Constraints |
| :--- | :--- | :--- |
| prescription_id | INT | PRIMARY KEY, AUTO_INCREMENT |
| appointment_id | INT | FOREIGN KEY -> appointments(appointment_id) |
| medicine | VARCHAR(255) | NOT NULL |
| dosage | VARCHAR(100) | NOT NULL |
| notes | TEXT | NULL |

## Relationships
- One Doctor can have Many Appointments
- One Patient can have Many Appointments
- One Appointment can have One Prescription
