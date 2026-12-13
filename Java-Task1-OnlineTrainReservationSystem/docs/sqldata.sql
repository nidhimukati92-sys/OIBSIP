USE train_reservation_db;
DESCRIBE users;
DESCRIBE trains;
DESCRIBE passengers;
DESCRIBE bookings;
show create table bookings;
select*from users;
select*from trains;
select*from bookings;
select*from passengers;
select*from bookings where booking_id=1;
SELECT user_id, username, role
FROM users;
update users set password="train2026" where username="admin";
describe trains;
describe users;
select user_id,username,role from users;
ALTER TABLE users ADD COLUMN full_name VARCHAR(100),
ADD COLUMN email VARCHAR(100),
 ADD COLUMN phone VARCHAR(15),
 ADD COLUMN role VARCHAR(20) DEFAULT 'user';
UPDATE users
SET role = 'admin'
WHERE username = 'admin';
describe users;