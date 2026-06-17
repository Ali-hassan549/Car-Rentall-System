import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 5 Luxury Cars
        Car car1 = new Car(1, "Rolls-Royce Phantom", 15000);
        Car car2 = new Car(2, "Mercedes-Maybach S-Class", 12000);
        Car car3 = new Car(3, "Bentley Flying Spur", 14000);
        Car car4 = new Car(4, "BMW 7 Series", 10000);
        Car car5 = new Car(5, "Range Rover SV", 11000);

        System.out.print("Enter your name: ");
        String name = sc.nextLine();
        Customer customer = new Customer(name);

        while (true) {
            try {
                System.out.println("\n--- Car Rental Menu ---");
                System.out.println("1. Rent a Car");
                System.out.println("2. Return a Car");
                System.out.println("3. Exit");
                System.out.print("Choose option: ");
                int option = sc.nextInt();

                if (option == 1) {
                    System.out.println("\nAvailable Cars:");
                    Car[] cars = {car1, car2, car3, car4, car5};
                    for (Car c : cars) {
                        if (c.isAvailable()) {
                            System.out.println(c.getCarId() + ". " + c.getModel() + " - Rs." + c.getRentPerDay() + "/day");
                        }
                    }

                    System.out.print("Enter Car ID to rent: ");
                    int choice = sc.nextInt();
                    System.out.print("Enter number of days: ");
                    int days = sc.nextInt();

                    Car selectedCar = null;
                    switch (choice) {
                        case 1: selectedCar = car1; break;
                        case 2: selectedCar = car2; break;
                        case 3: selectedCar = car3; break;
                        case 4: selectedCar = car4; break;
                        case 5: selectedCar = car5; break;
                        default: System.out.println("Invalid Car ID!"); continue;
                    }

                    if (selectedCar.isAvailable()) {
                        selectedCar.rentCar();
                        Booking booking = new Booking(selectedCar, days);
                        booking.printBill(customer);

                        Payment payment = new CashPay();
                        payment.pay(booking.getTotalAmount());
                    } else {
                        System.out.println("Error: Car is not available!");
                    }
                } 
                else if (option == 2) {
                    System.out.print("Enter Car ID to return: ");
                    int returnId = sc.nextInt();
                    Car returnCar = null;
                    switch (returnId) {
                        case 1: returnCar = car1; break;
                        case 2: returnCar = car2; break;
                        case 3: returnCar = car3; break;
                        case 4: returnCar = car4; break;
                        case 5: returnCar = car5; break;
                        default: System.out.println("Invalid Car ID!"); continue;
                    }

                    if (!returnCar.isAvailable()) {
                        returnCar.returnCar();
                        System.out.println(returnCar.getModel() + " has been returned successfully!");
                    } else {
                        System.out.println("Error: This car was not rented.");
                    }
                } 
                else if (option == 3) {
                    System.out.println("Thank you for using Car Rental System!");
                    break;
                } 
                else {
                    System.out.println("Invalid option! Please choose 1, 2, or 3.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Error: Invalid input! Please enter numbers only.");
                sc.nextLine(); // clear invalid input
            } catch (Exception e) {
                System.out.println("Unexpected error occurred: " + e.getMessage());
            } finally {
                System.out.println("Input process completed. If there was an error, it has been handled.");
            }
        }

        sc.close();
    }
}

