# Smart College Facility Monitoring System

A web and IoT project to manage college complaints and monitor water.

## Features
- Student, staff and admin dashboards
- Complaint registration and tracking
- Water quality (TDS) and water level monitoring
- Cleaning schedule, alerts and reports

## Tech Stack
Java, Spring Boot, MySQL, HTML, CSS, JavaScript, ESP8266

## How to Run
1. Create a MySQL database `smart_college` and import `database/schema.sql`
2. Set the `DB_PASSWORD` environment variable
3. In `backend/smart-college`, run `.\mvnw.cmd spring-boot:run`
4. Open `frontend/index.html`
5. For IoT, add `secrets.h` (`SECRET_SSID`, `SECRET_PASS`) and set `serverURL` to your computer's IP
## Screenshots
<img width="1329" height="588" alt="Screenshot 2026-12-30 124153" src="https://github.com/user-attachments/assets/6bde69d8-1228-44d2-96a5-87929d427b56" />
<img width="1328" height="599" alt="Screenshot 2026-12-30 124144" src="https://github.com/user-attachments/assets/80bc0a65-e1c3-4cff-8ac2-1da6329865c1" />
<img width="1221" height="527" alt="Screenshot 2026-12-30 124129" src="https://github.com/user-attachments/assets/d9656997-ed16-45c8-9752-aadb02b715c5" />
