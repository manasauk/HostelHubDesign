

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




## Add Student
<img width="959" height="493" alt="Add Student" src="https://github.com/user-attachments/assets/01d7892c-cc65-456d-94aa-15a68fd96367" />

## Update Student
<img width="958" height="509" alt="Update Student" src="https://github.com/user-attachments/assets/cc1aa78a-8a2b-47c8-973b-c895dcb56aa9" />

## Delete Student
<img width="960" height="471" alt="Delete Student" src="https://github.com/user-attachments/assets/320a3cb7-c7c5-44aa-b551-408131418190" />

## Reports
<img width="951" height="481" alt="Reports" src="https://github.com/user-attachments/assets/5fe2eca1-8e6c-4998-950c-6c4c59d930eb" />










