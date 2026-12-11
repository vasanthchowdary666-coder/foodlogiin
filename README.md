# FoodLogiin

A Java/Jakarta EE food delivery web application built with **HTML, CSS, JavaScript, JSP, Servlets, and JDBC (MySQL)** on macOS using Eclipse and Apache Tomcat 10.1.

## Tech Stack
- **Frontend:** HTML5, CSS3 (`src/main/webapp/assets/css/`), JavaScript (`src/main/webapp/assets/js/`), JSP (`src/main/webapp/*.jsp`)
- **Backend:** Java, Jakarta Servlets (`src/main/java/com/tap/contoller/`), DAO pattern (`dao/`, `daoimp/`), POJOs (`model/`)
- **Database:** MySQL with JDBC (`mysql-connector-j-9.2.0.jar`)
- **Server / IDE:** Apache Tomcat 10.1, Eclipse Dynamic Web Project

## Project Structure
- `src/main/java/com/tap/contoller/` — Servlets (`RestaurantController`, `MenuController`, `CartController`, `CheckoutController`, `OrdersController`, `LoginController`, `SignupController`, `LogoutController`)
- `src/main/java/com/tap/dao/` & `src/main/java/com/tap/daoimp/` — DAO interfaces and JDBC implementations for `user`, `restaurant`, `menu`, `orders`, and `orderitem`
- `src/main/java/com/tap/model/` — Model classes (`User`, `Restaurant`, `Menu`, `Cart`, `CartItem`, `Order`, `OrderItem`)
- `src/main/java/com/tap/util/Dbconnection.java` — JDBC connection helper
- `src/main/webapp/` — JSP pages, includes (`navbar.jsp`, `footer.jsp`), CSS/JS assets, and `WEB-INF/web.xml`
- `database/add_orderitem_quantity.sql` — SQL migration adding `quantity` to `orderitem`

## Database Setup
1. Create the MySQL database `food_delivery_application` with tables `user`, `restaurant`, `menu`, `orders`, and `orderitem`.
2. If upgrading an existing `orderitem` table without a `quantity` column, run:
   ```sql
   SOURCE database/add_orderitem_quantity.sql;
   ```
3. Configure database credentials using **either** environment variables or a local `db.properties` file:
   - **Option A (`db.properties`):** Copy `src/main/java/db.properties.example` to `src/main/java/db.properties` (gitignored) and update `db.url`, `db.username`, and `db.password`.
   - **Option B (Environment variables):** Set `FOODLOGIN_DB_URL`, `FOODLOGIN_DB_USER`, and `FOODLOGIN_DB_PASSWORD`.

## Running Locally (Eclipse + Tomcat 10.1)
1. Import the project into Eclipse as an **Existing Projects into Workspace** (Dynamic Web Project).
2. Configure **Apache Tomcat v10.1** as the target runtime.
3. Run on Server and open `http://localhost:8080/FoodLogin/`.
