Online-Ticket-Booking-Full
==========================
Quick start (local MySQL):
 1. Create MySQL DB and user:
    CREATE DATABASE ticketdb;
    CREATE USER 'ticketuser'@'localhost' IDENTIFIED BY 'ticketpass';
    GRANT ALL PRIVILEGES ON ticketdb.* TO 'ticketuser'@'localhost';
    FLUSH PRIVILEGES;
 2. In terminal: cd backend
    mvn clean package
    mvn spring-boot:run
 3. Open http://localhost:8080
Demo: register a user and login. Events preloaded by EventService.
