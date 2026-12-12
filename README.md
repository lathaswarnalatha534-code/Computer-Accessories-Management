# Computer Accessories Management System

Beginner-friendly Java Maven Servlet web application.

## Technologies
- Java 17, Maven, Jakarta Servlet 6.0
- HTML, CSS, Apache Tomcat 10.1+

## Features
- Add and delete products
- View product inventory
- Search by product name or category
- Update stock quantities
- Low-stock indicator for 10 or fewer units
- Record sales and automatically reduce stock
- View sales history

## Run
1. Extract the ZIP.
2. Open the folder containing `pom.xml` as a Maven project in Eclipse or IntelliJ.
3. Run `mvn clean package`.
4. Deploy `target/ComputerAccessoriesManagementSystem.war` to Tomcat 10.1 or later.
5. Visit `http://localhost:8080/ComputerAccessoriesManagementSystem/`.

## Note
This demo uses in-memory Java lists; data resets when the server restarts. It has no database, authentication, or production security controls.
