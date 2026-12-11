# FoodLogiin

A Java / Jakarta EE food delivery web application built with **HTML, CSS, JavaScript, JSP, Servlets, and JDBC (MySQL)** on macOS using Eclipse and Apache Tomcat 10.1.

## Tech Stack
- **Frontend:** HTML5, CSS3 (`src/main/webapp/assets/css/`), JavaScript (`src/main/webapp/assets/js/`), JSP (`src/main/webapp/*.jsp`)
- **Backend:** Java, Jakarta Servlets (`src/main/java/com/tap/contoller/`), DAO pattern (`dao/`, `daoimp/`), POJOs (`model/`)
- **Database:** MySQL with JDBC (`mysql-connector-j-9.2.0.jar`)
- **Server / IDE:** Apache Tomcat 10.1, Eclipse Dynamic Web Project, Docker

## Project Structure
- `src/main/java/com/tap/contoller/` — Servlets (`RestaurantController`, `MenuController`, `CartController`, `CheckoutController`, `OrdersController`, `LoginController`, `SignupController`, `LogoutController`)
- `src/main/java/com/tap/dao/` & `src/main/java/com/tap/daoimp/` — DAO interfaces and JDBC implementations for `user`, `restaurant`, `menu`, `orders`, and `orderitem`
- `src/main/java/com/tap/model/` — Model classes (`User`, `Restaurant`, `Menu`, `Cart`, `CartItem`, `Order`, `OrderItem`)
- `src/main/java/com/tap/util/Dbconnection.java` — JDBC connection helper
- `src/main/webapp/` — JSP pages, includes (`navbar.jsp`, `footer.jsp`), CSS/JS assets, and `WEB-INF/web.xml`
- `database/schema.sql` — Full MySQL schema (`food_delivery_application`)
- `database/add_orderitem_quantity.sql` — Migration adding `quantity` to an older `orderitem` table
- `Dockerfile` — Multi-stage Tomcat 10.1 container build for Docker / Render / Railway

## Database Setup
1. Run the schema script in MySQL:
   ```sql
   SOURCE database/schema.sql;
   ```
   *(If upgrading an older `orderitem` table without `quantity`, run `database/add_orderitem_quantity.sql`.)*
2. Configure database credentials using **either** environment variables or a local `db.properties` file:
   - **Option A (`db.properties`):** Copy `src/main/java/db.properties.example` to `src/main/java/db.properties` (gitignored) and set `db.url`, `db.username`, and `db.password`.
   - **Option B (Environment variables):** Set `FOODLOGIN_DB_URL`, `FOODLOGIN_DB_USER`, and `FOODLOGIN_DB_PASSWORD`.

## Running Locally (Eclipse + Tomcat 10.1)
1. Import the project into Eclipse as **Existing Projects into Workspace** (Dynamic Web Project).
2. Set **Apache Tomcat v10.1** as the Target Runtime.
3. Run on Server and open `http://localhost:8080/FoodLogin/`.

## Cloud Deployment (Docker / Render / Railway)
> **Note:** Vercel hosts static sites and Node/Python/Go serverless functions, not Java `.war` / JSP / Tomcat apps. Use a Docker-compatible host such as **Render**, **Railway**, or **Fly.io** with a hosted MySQL database.

1. Connect this repository on **Render** (Web Service -> Docker) or **Railway**.
2. Set environment variables on your service:
   - `FOODLOGIN_DB_URL` (e.g. `jdbc:mysql://<host>:<port>/food_delivery_application`)
   - `FOODLOGIN_DB_USER`
   - `FOODLOGIN_DB_PASSWORD`
3. Deploy — the included `Dockerfile` compiles the Java sources, packages `ROOT.war`, and starts Apache Tomcat 10.1 on `$PORT`.
