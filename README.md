# Ticket Booking System

## Overview
This project is a robust Spring Boot-based Ticket Booking System for bus travel. It supports segment-wise seat availability management, ticket booking, payment processing, user feedback, and optional food orders during journeys.

## Features
- User registration and role management (User, Driver, Admin)  
- Bus and route management with multiple stops  
- Journey scheduling with assigned buses and drivers  
- Real-time seat availability tracking per journey segment  
- Booking and payment processing with multiple payment methods  
- User feedback and ratings for bus, journey, and driver experience  
- Optional meal ordering linked to bookings

## Technologies Used
- Java 21 & Spring Boot 3.5.6  
- Spring Data JPA with Hibernate  
- MySQL database  
- Thymeleaf templating for future UI  
- Maven for build and dependency management

## Architecture
The database schema and relationships are modeled and managed via JPA entities with a corresponding ER diagram saved in the `docs/` directory.

## Future Enhancements
- Complete service layer and RESTful API implementation  
- Develop security with Spring Security  
- Build comprehensive front-end UI using Thymeleaf  
- Incorporate food ordering and attendance tracking integrations

## License
This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## Author
Rangaraju Vijay Mohan - vijaymohanrangaraju@gmail.com

### Setup
1. Create the MySQL database:
