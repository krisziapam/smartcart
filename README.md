# TrustCart - Complete Spring Boot Prototype

TrustCart is a green, trust-focused ecommerce prototype with buyer shopping pages, seller access, admin approval, checkout, simulated payment options, order tracking, and refund requests.

## Demo Routes

- Buyer marketplace: http://localhost:8080/
- Cart: http://localhost:8080/cart
- Checkout: http://localhost:8080/checkout
- Track order: http://localhost:8080/track
- Refund center: http://localhost:8080/refund
- Seller center: http://localhost:8080/seller
- Seller login: http://localhost:8080/seller/login
- Seller application: http://localhost:8080/seller/apply
- Admin dashboard: http://localhost:8080/admin

## Demo Seller Accounts

Use these emails on the Seller Login page:

- greentech@trustcart.demo
- localgoods@trustcart.demo
- ecohome@trustcart.demo

No password is required because this is a school prototype. The seller access is simulated through session login.

## Run Locally - Easiest Mode

This project runs immediately using H2 in-memory database by default.

```bash
mvn spring-boot:run
```

Open:

```txt
http://localhost:8080
```

## Run with PostgreSQL

Create a PostgreSQL database:

```sql
CREATE DATABASE trustcart_db;
```

Run with environment variables:

### Windows PowerShell

```powershell
$env:SPRING_PROFILES_ACTIVE="postgres"
$env:SPRING_DATASOURCE_URL="jdbc:postgresql://localhost:5432/trustcart_db"
$env:SPRING_DATASOURCE_USERNAME="postgres"
$env:SPRING_DATASOURCE_PASSWORD="your_password"
mvn spring-boot:run
```

### macOS/Linux

```bash
export SPRING_PROFILES_ACTIVE=postgres
export SPRING_DATASOURCE_URL=jdbc:postgresql://localhost:5432/trustcart_db
export SPRING_DATASOURCE_USERNAME=postgres
export SPRING_DATASOURCE_PASSWORD=your_password
mvn spring-boot:run
```

## GitHub Upload

```bash
git init
git add .
git commit -m "Initial TrustCart prototype"
git branch -M main
git remote add origin https://github.com/YOUR_USERNAME/trustcart.git
git push -u origin main
```

## Recommended Free Hosting for Demo

Recommended setup:

1. Push this project to GitHub.
2. Create a free PostgreSQL database using Neon or Supabase.
3. Deploy the Spring Boot app on Render using Dockerfile.
4. Add these Render environment variables:
   - SPRING_PROFILES_ACTIVE=postgres
   - SPRING_DATASOURCE_URL=jdbc:postgresql://YOUR_HOST/YOUR_DB?sslmode=require
   - SPRING_DATASOURCE_USERNAME=YOUR_DB_USER
   - SPRING_DATASOURCE_PASSWORD=YOUR_DB_PASSWORD

## Prototype Notes

- Payment is simulated only. No real money is processed.
- Seller verification is simulated through admin approval.
- Product approval is simulated through admin approval.
- Product reviews and trust scores use sample/rule-based data.
- Delivery tracking uses mock order statuses.

## Visible Database Files

A `database/` folder is included for instructors who require SQL scripts:

- `database/schema.sql` - PostgreSQL table creation script
- `database/seed-data.sql` - sample sellers and products
- `database/README.md` - H2 and PostgreSQL setup guide

Important: The application also creates database tables automatically through Spring Boot JPA/Hibernate. That is why you may not see a manual database script in older copies of the ZIP.
