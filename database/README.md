# TrustCart Database

The project has two database options:

## Option 1: Easy local demo with H2
This is the default mode. No database installation is needed.

Run:

```bash
mvn spring-boot:run
```

Open:

```text
http://localhost:8080
```

H2 console:

```text
http://localhost:8080/h2-console
```

Use JDBC URL:

```text
jdbc:h2:mem:trustcartdb
```

Username:

```text
sa
```

Password: leave blank.

## Option 2: PostgreSQL
Create the database manually:

```sql
CREATE DATABASE trustcart_db;
```

Then run Spring Boot using the PostgreSQL profile:

```bash
SPRING_PROFILES_ACTIVE=postgres \
SPRING_DATASOURCE_URL=jdbc:postgresql://localhost:5432/trustcart_db \
SPRING_DATASOURCE_USERNAME=postgres \
SPRING_DATASOURCE_PASSWORD=your_password \
mvn spring-boot:run
```

Spring Boot JPA can create the tables automatically.

If your instructor requires visible SQL files, use:

1. `schema.sql` for table creation
2. `seed-data.sql` for sample sellers and products
