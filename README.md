# 🚗 Car Rental System (Java OOP Project)

A simple **console-based Car Rental System** built in Java using the **four principles of Object-Oriented Programming (OOP)**:
- Encapsulation
- Inheritance
- Polymorphism
- Abstraction

This project demonstrates renting and returning luxury cars, generating bills, and handling errors gracefully.

---

## 📂 Project Structure
CarRentalSystem/
│
├── Car.java          # Car details (Encapsulation)
├── Customer.java     # Customer information
├── Booking.java      # Rent calculation & bill
├── Payment.java      # Abstract class (Abstraction)
├── CashPay.java      # Payment implementation (Inheritance + Polymorphism)
├── Main.java         # Console runner with menu & error handling


---

## ✨ Features
- Rent a luxury car (5 options available)
- Return a rented car
- Generate rental bill
- Cash payment option
- Error handling with `try-catch`
- Demonstrates all 4 OOP principles

---

## 🚘 Available Cars
1. Rolls-Royce Phantom – Rs. 15,000/day  
2. Mercedes-Maybach S-Class – Rs. 12,000/day  
3. Bentley Flying Spur – Rs. 14,000/day  
4. BMW 7 Series – Rs. 10,000/day  
5. Range Rover SV – Rs. 11,000/day  

---

## ▶️ How to Run
1. Clone the repository:
   ```bash
   git clone https://github.com/Ali-hassan549/car-rental-system.git
2. Open the project in your IDE (VS Code, IntelliJ, Eclipse).

3. Compile the files:
                 javac *.java
4. Run the program:
                 java Main



## Sample Console Output
Enter your name: Ali

--- Car Rental Menu ---
1. Rent a Car
2. Return a Car
3. Exit
Choose option: 1

Available Cars:
1. Rolls-Royce Phantom - Rs.15000/day
2. Mercedes-Maybach S-Class - Rs.12000/day
...

Enter Car ID to rent: 2
Enter number of days: 3

Customer: Ali
Car: Mercedes-Maybach S-Class
Days: 3
Total Rent: Rs.36000
Paid Rs.36000 in Cash.



🧑‍🏫 OOP Principles Demonstrated
Encapsulation: Car fields are private, accessed via methods.
Inheritance: CashPay extends Payment.
Polymorphism: pay() method behaves differently for different payment types.
Abstraction: Payment class defines structure without implementation.



⚡ Future Improvements
Add multiple payment methods (Card, Online).
Connect with a database for storing bookings.
Add more car categories (SUV, Economy, Sports).
Implement user authentication.



📌 Author
Developed by Ali Hassan
