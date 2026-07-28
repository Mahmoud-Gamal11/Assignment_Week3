public class Car {
    private static final double TAX_RATE = 0.14;

    private static int carCount = 0;

    private int carId;
    private String brand;
    private String model;
    private int year;
    private double dailyPrice;
    private boolean available;

    public Car(int carId, String brand, String model, int year, double dailyPrice) {
        this.carId = carId;
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.dailyPrice = dailyPrice;
        this.available = true;
        carCount++;
    }

    public Car(int carId, String brand, String model, int year, double dailyPrice, boolean available) {
        this(carId, brand, model, year, dailyPrice);
        this.available = available;
    }

    public static double getTaxRate() {
        return TAX_RATE;
    }

    public static int getCarCount() {
        return carCount;
    }

    public int getCarId() {
        return carId;
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public int getYear() {
        return year;
    }

    public double getDailyPrice() {
        return dailyPrice;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setDailyPrice(double dailyPrice) {
        this.dailyPrice = dailyPrice;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public double calculateRentalCost(int days) {
        double base = dailyPrice * days;
        double tax = base * TAX_RATE;
        return base + tax;
    }

    public int getMinimumRentalDays() {
        return 1;
    }

    public void displayInfo() {
        System.out.println("Car ID     : " + carId);
        System.out.println("Brand      : " + brand);
        System.out.println("Model      : " + model);
        System.out.println("Year       : " + year);
        System.out.println("Daily Price: " + dailyPrice + " EGP");
        System.out.println("Status     : " + (available ? "Available" : "Rented"));
    }

    @Override
    public String toString() {
        String status = available ? "Available" : "Rented";
        return "Car ID : " + carId
                + "\nBrand : " + brand
                + "\nModel : " + model
                + "\nYear : " + year
                + "\nDaily Price : " + dailyPrice
                + "\nStatus : " + status;
    }
}