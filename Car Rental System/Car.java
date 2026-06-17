public class Car {
    private int carId;
    private String model;
    private double rentPerDay;
    private boolean available;

    public Car(int carId, String model, double rentPerDay) {
        this.carId = carId;
        this.model = model;
        this.rentPerDay = rentPerDay;
        this.available = true;
    }

    public boolean isAvailable() { return available; }
    public void rentCar() { available = false; }
    public void returnCar() { available = true; }
    public double getRentPerDay() { return rentPerDay; }
    public String getModel() { return model; }
    public int getCarId() { return carId; }
}
