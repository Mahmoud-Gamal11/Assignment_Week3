public class LuxuryCar extends Car {

    private static final int MINIMUM_RENTAL_DAYS = 3;

    private double insuranceFee;

    public LuxuryCar(int carId, String brand, String model, int year, double dailyPrice, double insuranceFee) {
        super(carId, brand, model, year, dailyPrice);
        this.insuranceFee = insuranceFee;
    }

    public double getInsuranceFee() {
        return insuranceFee;
    }

    @Override
    public int getMinimumRentalDays() {
        return MINIMUM_RENTAL_DAYS;
    }
    public void setInsuranceFee(double insuranceFee) {
        this.insuranceFee = insuranceFee;
    }

    @Override
    public double calculateRentalCost(int days) {
        return super.calculateRentalCost(days) + insuranceFee;
    }
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Insurance Fee      : " + insuranceFee + " EGP");
        System.out.println("Minimum Rental Days: " + MINIMUM_RENTAL_DAYS);
        System.out.println("Type               : Luxury Car");
    }

    @Override
    public String toString() {
        return super.toString()
                + "\nInsurance Fee : " + insuranceFee
                + "\nMinimum Rental Days : " + MINIMUM_RENTAL_DAYS;
    }
}