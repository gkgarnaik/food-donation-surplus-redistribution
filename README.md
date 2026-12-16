# FoodBridge — Food Donation & Surplus Redistribution Platform

Java 21, Spring Boot 3.5.8, Spring Security, JWT, JPA, MySQL, React and Vite. Portfolio prototype, not a production food safety or NGO verification service.

## Features
Donors register and list food, servings, pickup address, expiry and storage notes. NGOs register, claim available donations and confirm delivery after donor-confirmed pickup. Admin can view and cancel open listings. Dashboard counts and five-second polling. Optimistic locking prevents concurrent claims from silently overwriting each other. NGO registration is self-service; real-world verification is not implemented. Expiry checks do not certify food safety.

## Windows setup
Create a separate database in MySQL Workbench:
```sql
CREATE DATABASE IF NOT EXISTS food_donation_db;
```
Copy `.mvn`, `mvnw`, and `mvnw.cmd` from your previous project into this folder (or use installed Maven with `mvn` instead).
Open this folder in VS Code and run in PowerShell:
```powershell
$env:DB_URL='jdbc:mysql://localhost:3306/food_donation_db'
$env:DB_USER='root'
$env:DB_PASSWORD=[System.Net.NetworkCredential]::new('',(Read-Host 'MySQL password' -AsSecureString)).Password
$env:JWT_SECRET=[guid]::NewGuid().ToString()+[guid]::NewGuid().ToString()
$env:ADMIN_PASSWORD=[System.Net.NetworkCredential]::new('',(Read-Host 'Choose admin password' -AsSecureString)).Password
.\mvnw.cmd clean test
.\mvnw.cmd spring-boot:run
```
Admin email: `admin@example.com`. Choose a password of at least eight characters. Seed runs only if the admin account does not exist. Keep the terminal open. In another terminal:
```powershell
cd frontend
npm.cmd install
npm.cmd run dev
```
Open http://localhost:5174 (or the URL Vite prints). Backend port 8081. No credentials should be committed.

## Manual verification
Register separate donor and NGO accounts. Donor lists a future-expiry donation; NGO claims it; donor confirms pickup; NGO confirms delivery. Check dashboard counts, cancellation, invalid transitions, expired listings, duplicate registration, and role restrictions. Verify persistence after restart. The included H2 test is a context smoke test only. Run `npm.cmd run build` in frontend to check bundling. This source has not been executed in the generation environment.

## GitHub
Review all staged files for secrets, then initialize Git, commit, and push to a new public repository. Do not commit actual donor addresses or personal data. Add screenshots using fictional demo data.
