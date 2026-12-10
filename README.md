ELECTRICITY BILLING SYSTEM - NetBeans me run kaise kare

Is project me MySQL / XAMPP ki zarurat nahi hai.
Database (H2) project ke andar lib/h2.jar me hi hai. Tables apne aap ban jate hain.

STEPS

1. NetBeans kholo -> File -> Open Project -> folder "Electricity-Billing-System" select karo.
2. Project par right click -> Clean and Build (ek baar).
3. Project par right click -> Run (ya F6). Splash screen aayegi, fir Login.

LOGIN
Admin    : admin / admin123   (Login as: Admin)
Customer : rahul / rahul123   (Login as: Customer, meter 1001)

DEMO ORDER

1. Admin login -> New Customer -> Meter Info save karo
2. Admin -> Calculate Bill (meter chuno, units daalo, month chuno)
3. Admin -> Customer Details / Deposit Details
4. Logout -> Signup (Customer) -> Customer login
5. Customer -> Pay Bill -> Generate Bill

AGAR ERROR AAYE

* Library not found: Project -> Properties -> Libraries -> Add JAR -> lib/h2.jar
* Main class error: Properties -> Run -> Main Class -> electricity.billing.system.Splash
* Data reset karna ho: NetBeans band karke "data" folder delete kar do.
* \# Electricity Billing System
* 
* Desktop app in Java Swing with an embedded H2 database.
* \## Features
* 
* \- Admin and customer login
* \- Add customers and meter info
* \- Calculate and pay bills
* \## Technologies
* 
* \- Java Swing
* \- H2 database (lib/h2.jar)
* \- NetBeans (Ant)

