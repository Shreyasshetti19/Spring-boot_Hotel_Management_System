-- Sample Rooms
INSERT INTO rooms (room_number, availability, status, price, type) VALUES ('101', 'Available', 'Cleaned', 1500.0, 'Single Bed');
INSERT INTO rooms (room_number, availability, status, price, type) VALUES ('102', 'Available', 'Cleaned', 1500.0, 'Single Bed');
INSERT INTO rooms (room_number, availability, status, price, type) VALUES ('103', 'Occupied', 'Cleaned', 2500.0, 'Double Bed');
INSERT INTO rooms (room_number, availability, status, price, type) VALUES ('201', 'Available', 'Dirty', 3000.0, 'Double Bed');
INSERT INTO rooms (room_number, availability, status, price, type) VALUES ('202', 'Available', 'Cleaned', 1800.0, 'Single Bed');
INSERT INTO rooms (room_number, availability, status, price, type) VALUES ('203', 'Available', 'Cleaned', 2800.0, 'Double Bed');
INSERT INTO rooms (room_number, availability, status, price, type) VALUES ('301', 'Available', 'Cleaned', 4500.0, 'Double Bed');
INSERT INTO rooms (room_number, availability, status, price, type) VALUES ('302', 'Available', 'Cleaned', 1200.0, 'Single Bed');

-- Sample Drivers
INSERT INTO drivers (name, age, gender, company, brand, available, location) VALUES ('John Doe', 35, 'Male', 'Uber', 'Toyota Camry', 'Available', 'Airport');
INSERT INTO drivers (name, age, gender, company, brand, available, location) VALUES ('Jane Smith', 28, 'Female', 'Lyft', 'Honda Civic', 'Available', 'Main Square');

-- Sample Employees
INSERT INTO employees (name, age, gender, job, salary, phone, email, aadhar) VALUES ('Admin User', 30, 'Male', 'Manager', 50000.0, '1234567890', 'admin@hms.com', '123456789012');

-- Default Admin User creation moved to HotelManagementSystemApplication.java (CommandLineRunner)
