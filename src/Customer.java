public class Customer {

    private static int customerCount;

    private int customerId;
    private String name;
    private String phone;
    private int rentedCarId;
    private int numberOfRentedDays;
    private double totalPaid;

    public Customer(int customerId, String name, String phone, int rentedCarId) {
        this.customerId = customerId;
        this.name = name;
        this.phone = phone;
        this.rentedCarId = rentedCarId;
        this.numberOfRentedDays = 0;
        this.totalPaid = 0.0;
        customerCount++;
    }

    public Customer(int customerId, String name, String phone) {
        this(customerId, name, phone, -1);
    }

    public static int getCustomerCount() {
        return customerCount;
    }

    public int getCustomerId() {
        return customerId;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public int getRentedCarId() {
        return rentedCarId;
    }

    public int getNumberOfRentedDays() {
        return numberOfRentedDays;
    }

    public double getTotalPaid() {
        return totalPaid;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void recordRental(int carId, int days, double amountPaid) {
        this.rentedCarId = carId;
        this.numberOfRentedDays = days;
        this.totalPaid += amountPaid;
    }

    public void clearRental() {
        this.rentedCarId = -1;
        this.numberOfRentedDays = 0;
    }

    public void displayInfo() {
        System.out.println("Customer ID   : " + customerId);
        System.out.println("Name          : " + name);
        System.out.println("Phone         : " + phone);
        System.out.println("Rented Car ID : " + (rentedCarId == -1 ? "None" : String.valueOf(rentedCarId)));
        System.out.println("Rented Days   : " + numberOfRentedDays);
        System.out.println("Total Paid    : " + totalPaid + " EGP");
    }

    @Override
    public String toString() {
        return "Customer ID : " + customerId
                + "\nName : " + name
                + "\nPhone : " + phone
                + "\nRented Car : " + rentedCarId
                + "\nRented Days : " + numberOfRentedDays
                + "\nTotal Paid : " + totalPaid;
    }
}