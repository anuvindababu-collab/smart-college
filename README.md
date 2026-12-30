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
