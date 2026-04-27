# ProjektDominikKania

A Java EE 7 web application built with JSF and PrimeFaces, running on Apache Tomcat. The app provides a login-protected interface for managing user and car data, backed by a Microsoft SQL Server database.

## Technology Stack

- **Java 8**
- **JSF 2.x** (JavaServer Faces) + **PrimeFaces 11.0.0**
- **JPA 2.2** with EclipseLink 2.7.10
- **CDI** (Contexts and Dependency Injection)
- **Apache Tomcat** (with DataSourceRealm for authentication)
- **Microsoft SQL Server**
- **Maven** (build tool, packages as WAR)

## Project Structure

```
src/main/java/com/tai/
├── controllers/
│   ├── ApplicationController.java       # Application-scoped bean (app version)
│   ├── ApplicationControllerXML.java    # Reads student name from faces-config.xml
│   ├── CarJSFManagedBeanSession.java    # Session bean managing car list
│   ├── NewJSFManagedBeanSession.java    # Session bean managing user list (DB-backed)
│   └── SessionController.java          # Session bean (logout, navigation)
├── dao/
│   ├── TUzytkownikJpaController.java    # JPA DAO for t_uzytkownik table
│   └── exceptions/                      # DAO-specific exceptions
├── data/
│   └── Car.java                         # Car model (in-memory)
├── entity/
│   └── TUzytkownik.java                 # JPA entity mapped to t_uzytkownik table
├── filters/
│   └── CacheFilter.java                 # Servlet filter - disables browser caching
└── to/
    └── UserTO.java                      # Transfer Object for user data

src/main/webapp/
├── views/
│   ├── index.xhtml                      # Main dashboard (protected)
│   ├── messages.xhtml                   # Static messages view
│   ├── table.xhtml                      # User table (DB data, sortable, editable)
│   └── table2.xhtml                     # Car table (in-memory data, editable)
├── logonWindow.xhtml                    # Login page
├── logoutWindow.xhtml                   # Logout page
├── errorWindow.xhtml                    # Login error page
└── resources/css/styles.css
```

## Database Setup

The application uses two separate JNDI datasources configured on the Tomcat server:

### 1. Authentication datasource (`jdbc/authority`)

Used by Tomcat's `DataSourceRealm` for login. Requires two tables:

```sql
CREATE TABLE users (
    user_name VARCHAR(50) NOT NULL PRIMARY KEY,
    user_pass VARCHAR(50) NOT NULL
);

CREATE TABLE user_roles (
    user_name VARCHAR(50) NOT NULL,
    role_name VARCHAR(50) NOT NULL
);
```

Valid roles: `students`, `admin`

### 2. Application datasource (`jdbc/bazaTestowaMSSQL`)

SQL Server database (`tomcat` catalog, `dbo` schema). Requires:

```sql
CREATE TABLE t_uzytkownik (
    id    INT          NOT NULL PRIMARY KEY,
    imie  VARCHAR(50)  NOT NULL,
    nazwisko VARCHAR(50) NOT NULL,
    opis  VARCHAR(255),
    dane  VARBINARY(MAX)
);
```

### Tomcat datasource configuration (`conf/context.xml` or `conf/server.xml`)

Add both resources to Tomcat's configuration:

```xml
<Resource name="jdbc/authority"
          auth="Container"
          type="javax.sql.DataSource"
          driverClassName="com.microsoft.sqlserver.jdbc.SQLServerDriver"
          url="jdbc:sqlserver://HOST:1433;databaseName=DB_NAME"
          username="USER"
          password="PASS" />

<Resource name="jdbc/bazaTestowaMSSQL"
          auth="Container"
          type="javax.sql.DataSource"
          driverClassName="com.microsoft.sqlserver.jdbc.SQLServerDriver"
          url="jdbc:sqlserver://HOST:1433;databaseName=DB_NAME"
          username="USER"
          password="PASS" />
```

## Build & Deployment

### Requirements

- JDK 8
- Maven 3.x
- Apache Tomcat with Java EE support (e.g. TomEE) or GlassFish
- Microsoft JDBC Driver for SQL Server on the Tomcat classpath

### Build

```bash
mvn clean package
```

This produces `target/ProjektDominikKania-1.0-SNAPSHOT.war`.

### Deploy

Copy the WAR to Tomcat's `webapps/` directory, or deploy via the Tomcat Manager.

## Features

- **Form-based authentication** via Tomcat DataSourceRealm (`j_security_check`)
- **Role-based access control** — only `students` and `admin` roles can access views
- **HTTPS enforced** on protected resources (`CONFIDENTIAL` transport guarantee)
- **No browser caching** on any page (via `CacheFilter`)
- **Session timeout** after 30 minutes of inactivity
- **User table** — loads users from SQL Server, supports inline editing, add/delete rows, sort by last name (ascending/descending)
- **Car table** — in-memory car list with add, delete, edit, save, and refresh operations
- **Multilingual UI** — Polish and English (`messages_pl.properties`, `messages_en.properties`)
- **JSF navigation** — static, alias-based, and dynamic navigation examples
