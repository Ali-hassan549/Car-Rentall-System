public class Booking {
    private Car car;
    private int days;
    private double totalAmount;

    public Booking(Car car, int days) {
        this.car = car;
        this.days = days;
        this.totalAmount = car.getRentPerDay() * days;
    }

    public double getTotalAmount() { return totalAmount; }

    public void printBill(Customer customer) {
        System.out.println("Customer: " + customer.getName());
        System.out.println("Car: " + car.getModel());
        System.out.println("Days: " + days);
        System.out.println("Total Rent: Rs." + totalAmount);
    }
}
