# Marketplace Bidding System

A Java-based marketplace web application developed as part of the Web Development module at Technological University Dublin.

The application allows users to create accounts, list items for sale, browse the marketplace and place bids on items.

## Features

- User registration and login
- Session-based authentication and logout
- User profiles
- Marketplace item listings
- Item creation
- Bidding on listed items
- Personal bidding history
- Viewing bids on individual items
- MySQL database integration

## Technologies Used

- Java
- Apache Struts 2
- JavaServer Pages (JSP)
- JDBC
- MySQL
- Apache Tomcat
- HTML
- XML

## Architecture

The application follows the Model-View-Controller (MVC) architectural pattern.

- Model: Java classes representing users, items and bids.
- View: JSP pages providing the user interface.
- Controller: Struts action classes handling application logic and user requests.
- Database: MySQL relational database accessed through JDBC.

## Database

The database consists of three relational tables:

- Users
- Items
- Bids

SQL prepared statements are used for parameterised database queries.

## Project Structure

    MarketBiddingSystem/
    ├── WEB-INF/
    │   ├── classes/
    │   │   └── struts.xml
    │   ├── src/
    │   │   ├── Bid.java
    │   │   ├── BidAction.java
    │   │   ├── DBConnection.java
    │   │   ├── Item.java
    │   │   ├── ItemAction.java
    │   │   ├── User.java
    │   │   └── UserAction.java
    │   └── web.xml
    ├── database.sql
    ├── JSP pages
    ├── .gitignore
    └── README.md

## Local Setup

1. Install Java, MySQL and Apache Tomcat.
2. Execute database.sql to create the database.
3. Configure the following environment variables:
   - DB_URL
   - DB_USER
   - DB_PASSWORD
4. Add the required Struts libraries and MySQL Connector/J to WEB-INF/lib.
5. Compile the Java source files into WEB-INF/classes.
6. Deploy the application to Apache Tomcat.

External libraries and compiled files are excluded from this repository.

## Skills Demonstrated

- Object-oriented programming
- MVC architecture
- Relational database design
- SQL and JDBC
- Session management
- Server-side web development
- Input validation
- Exception handling

## Future Improvements

- Implement secure password hashing.
- Upgrade to a supported framework version.
- Introduce automated unit and integration testing.
- Improve the user interface.
- Introduce Maven for dependency management.

## Security Notice

This project was developed for educational purposes and local testing. It uses a legacy version of Apache Struts and plaintext password storage.

It is not intended for production deployment. Do not use real passwords or personal data.