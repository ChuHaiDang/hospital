INSERT INTO departments (id, name, description, image_url) VALUES
(1, 'Nội tổng quát', 'Khám nội tổng quát', NULL),
(2, 'Tim mạch', 'Khám tim mạch', NULL);

INSERT INTO users (id, full_name, email, password, phone, address, role) VALUES
(1, 'Admin', 'admin@clinic.com', 'admin', '0123456789', 'Hà Nội', 'ADMIN'),
(2, 'Bác sĩ A', 'doctorA@clinic.com', '123456', '0987654321', 'Hà Nội', 'DOCTOR'),
(3, 'Khách hàng 1', 'customer1@clinic.com', '123456', '0909000001', 'Hà Nội', 'CUSTOMER');

INSERT INTO doctors (id, full_name, phone, email, max_patients_per_day, training_process, description, base_price, department_id)
VALUES (1, 'Bác sĩ A', '0987654321', 'doctorA@clinic.com', 10, 'ĐH Y Hà Nội', 'Bác sĩ nội tổng quát', 300000, 1);

INSERT INTO exam_packages (id, name, description, price, schedule_description, department_id)
VALUES (1, 'Gói khám tổng quát A', 'Khám tổng quát cơ bản', 500000, 'Khám trong giờ hành chính', 1);
