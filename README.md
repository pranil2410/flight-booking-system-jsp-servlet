# MET Airlines — Air Ticket Reservation System

A dynamic web application for an Air Ticket Reservation System built using **Java Servlets**, **JSP**, **JDBC**, and **MySQL**, following a **layered architecture** (Model, DAO, Servlet, JSP) and deployed on **Apache Tomcat 10+**.


## Features

- **User Authentication & Session Management**
  - New users can register an account.
  - Registered users can log in with email and password.
  - Session persists until logout or session timeout (30 minutes).
- **Flight Search**
  - Flights can be added directly to the MySQL database.
  - Search flights by origin (`from`), destination (`to`), and `date`.
  - Uses `RequestDispatcher.forward()` when flights are available and `RequestDispatcher.include()` when no matches are found.
  - Displays flight number, route, date, time, and price.
- **Booking Management**
  - Book any available flight using the logged-in user's session ID and selected flight ID.
  - View all past and upcoming bookings on the **My Bookings** page.
  - Cancel previously booked flights.

## Tech Stack

- **Backend:** Java 17+, Jakarta Servlets 6.0, JSP, JDBC
- **Database:** MySQL 8.x
- **Build Tool:** Apache Maven
- **Server:** Apache Tomcat 10+
- **Frontend:** HTML, CSS, JSP



## Project Architecture (Layered)


METAirlines/
├── pom.xml
├── database.sql
└── src/main/
    ├── java/com/met/airlines/
    │   ├── util/       # DBConnection.java (JDBC connection utility)
    │   ├── model/      # User, Flight, Booking (POJOs)
    │   ├── dao/        # UserDAO, FlightDAO, BookingDAO (SQL operations)
    │   └── servlet/    # Controllers for Auth, Search, Booking & Cancellation
    └── webapp/
        ├── index.html
        ├── register.jsp
        ├── login.jsp
        ├── search.jsp
        ├── search-results.jsp
        └── my-booking.jsp


## Application Flow


index.html
 ├── Register ──► register.jsp ──► (redirect) login.jsp
 └── Login    ──► login.jsp    ──► (redirect) search.jsp
                                       ├── Found     ──► forward() ──► search-results.jsp ──► Book ──► my-booking.jsp
                                       └── Not Found ──► include() ──► search.jsp

## Database Schema

The application uses three tables in the `met_airlines` database:

- `user` (`id`, `name`, `email`, `password`)
- `flight` (`id`, `flight_number`, `from`, `to`, `date`, `flight_time`, `price`)
- `booking` (`id`, `user_id`, `flight_id`, `booking_date`) — `user_id` and `flight_id` are foreign keys referencing `user(id)` and `flight(id)`.



## Prerequisites

- [JDK 17+](https://www.oracle.com/java/technologies/javase/jdk17-archive-downloads.html)
- [Apache Maven](https://maven.apache.org/download.cgi)
- [MySQL Server 8.x](https://dev.mysql.com/downloads/mysql/8.0.html) (MySQL Command Line or Workbench)
- [Apache Tomcat 10+](https://tomcat.apache.org/download-10.cgi)
- Eclipse IDE for Enterprise Java and Web Developers (optional, recommended)


## Getting Started

### 1. Clone the Repository

git clone [https://github.com/pranil2410/](https://github.com/pranil2410/)<your-repo-name>.git
cd <your-repo-name>


### 2. Set Up the Database (MySQL Command Line)
use MySQL Command Line:
copy and paste the contents of `database.sql` directly into the `mysql>` prompt.

Verify tables and sample flights:

use met_airlines;
show tables;
select * from flight;


### 3. Configure Database Credentials
Open `src/main/java/com/met/airlines/util/DBConnection.java` and update `USER` and `PASSWORD` with your local MySQL credentials:

private static final String USER = "root";
private static final String PASSWORD = "password";


### 4. Run the Project

#### Option A: Using Eclipse IDE
1. Go to **File → Import → Maven → Existing Maven Projects**.
2. Select the project folder containing `pom.xml` and click **Finish**.
3. Configure **Apache Tomcat v10.x Server** in the **Servers** tab.
4. *(If port 8080 is in use)* Double-click the Tomcat server in Eclipse and change **HTTP/1.1** port to `8081` (and admin port to `8006`), then save.
5. Right-click the project → **Run As → Run on Server**.

#### Option B: Using Maven CLI

mvn clean package

Copy `target/METAirlines.war` into Tomcat's `webapps/` folder and start Tomcat (`bin/startup.bat` or `bin/startup.sh`).

### 5. Open in Browser

http://localhost:8081/METAirlines/index.html

*(Use `8080` if you did not change the default Tomcat port.)*



## Sample Test Data

After running `database.sql`, you can search using:
- **From:** `mumbai`
- **To:** `delhi`
- **Date:** `2026-12-25`

To manually add another flight from the MySQL command line:

insert into flight (flight_number, `from`, `to`, date, flight_time, price)
values ('ma404', 'pune', 'goa', '2026-12-28', '11:30:00', 3200.00);


## Author

**Made by Pranil Belge**
- GitHub: [@pranil2410](https://github.com/pranil2410)
- LinkedIn: [linkedin.com/in/pranil-belge-ml](https://www.linkedin.com/in/pranil-belge-ml)



## License

This project is open source and available for educational purposes.
