

**HostelHub – Hostel Management System**

[Click Here to Open HostelHub Dashboard](https://hostelhubdesign.onrender.com)




# HostelHub – Hostel Management System

Spring Boot + H2 database + HTML/CSS/JavaScript dashboard styled to match the supplied HostelHub screenshot.

## Requirements
- JDK 17 or later
- Apache Maven 3.8+

## Run in VS Code
1. Extract this ZIP.
2. Open the extracted `HostelHub_Design` folder in VS Code (the folder containing `pom.xml`).
3. Open Terminal > New Terminal.
4. Run `mvn spring-boot:run` (or use the full path to `mvn.cmd` if Maven is not on PATH).
5. Open http://localhost:8080.

## Database
H2 file database is stored in `./data/hosteldb`. H2 console: http://localhost:8080/h2-console
- JDBC URL: `jdbc:h2:file:./data/hosteldb`
- User: `sa`
- Password: leave blank

## Features
Dashboard summary, room occupants search, add student/fees, pending fees, student details, update, delete, and reports.

Note: This is a newly packaged project based on the screenshot and the H2 version's feature set. Existing MySQL records are not automatically imported. On the first run, three sample students are inserted so the dashboard initially displays 3 students, 3 occupied rooms, and ₹63,300.20 pending fees. You can delete these demo records and add your own.
# HostelHubDesign



![HostelHub Dashboard](https://github.com/user-attachments/assets/2d621a73-8fd8-4583-b08d-e73aa00f79a7)




Add student:











<img width="959" height="493" alt="add-student" src="https://github.com/user-attachments/assets/c9400c5f-d46c-4a77-a283-85007ed16a0f" />







delete:









<img width="960" height="471" alt="delete" src="https://github.com/user-attachments/assets/d8d167d4-2756-450a-b6a9-1cf67c76c425" />









update:







<img width="958" height="509" alt="update" src="https://github.com/user-attachments/assets/b02f1681-08f9-430d-997a-e1283f20181f" />









reports:







<img width="951" height="481" alt="reports" src="https://github.com/user-attachments/assets/667ed3c7-83d5-44f0-a2a9-a7e4d5272855" />










