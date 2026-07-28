import java.util.Scanner;

public class Main {

    static final int MAX_CARS = 20;
    static final int MAX_CUSTOMERS = 20;

    static Car[] cars = new Car[MAX_CARS];
    static int carCount = 0;

    static Customer[] customers = new Customer[MAX_CUSTOMERS];
    static int customerCount = 0;

    static double totalIncome = 0;

    static Scanner in = new Scanner(System.in);

    public static void printWelcomeBanner(){
        System.out.println("========================================");
        System.out.println("   WELCOME TO SPEEDWAY RENTALS SYSTEM");
        System.out.println("========================================");
    }

    public static void printMenu(){
        System.out.println("========================================");
        System.out.println("SPEEDWAY RENTALS SYSTEM");
        System.out.println("========================================");
        System.out.println("1. Add Regular Car");
        System.out.println("2. Add Luxury Car");
        System.out.println("3. Add Customer");
        System.out.println("4. Display All Cars");
        System.out.println("5. Display Available Cars");
        System.out.println("6. Rent a Car");
        System.out.println("7. Return a Car");
        System.out.println("8. Search Car by ID");
        System.out.println("9. Search Car by Brand");
        System.out.println("10. Display All Customers");
        System.out.println("11. Display Statistics");
        System.out.println("0. Exit");
        System.out.println("========================================");
    }

    public static void printGoodbye(){
        System.out.println("========================================");
        System.out.println("Thank you for using Speedway Rentals System!");
        System.out.println("Total Cars Registered      : " + carCount);
        System.out.println("Total Customers Registered : " + customerCount);
        System.out.println("Total Income Generated     : " + totalIncome + " EGP");
        System.out.println("========================================");
    }

    static boolean isValidInteger(String text){
        if (text==null||text.isEmpty()){
            return false;
        }
        return text.matches("-?\\d+");
    }

    static boolean isValidDouble(String text){
        if (text==null||text.isEmpty()){
            return false;
        }
        return text.matches("-?\\d+(\\.\\d+)?");
    }

    public static int readInt(String prompt){
        while (true){
            System.out.print(prompt);
            String input = in.nextLine().trim();

            if (!isValidInteger(input)){
                System.out.println("Error, Please Enter a whole number only. ");
                continue;
            }
            try{
                return Integer.parseInt(input);
            }catch (NumberFormatException e){
                System.out.println("Error: the number entered is not valid or is out of range.");
            }

        }
    }

    static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = in.nextLine().trim();

            if (!isValidDouble(input)) {
                System.out.println("Error: please enter a valid number (e.g. 500 or 499.99).");
                continue;
            }
            try {
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.println("Error: the number entered is not valid.");
            }
        }
    }

    public static String readNonEmptyString (String prompt){
        while (true){
            System.out.print(prompt);
            String input = in.nextLine().trim();
            if (!input.isEmpty()){
                return input;
            }
            System.out.println("Error: this field cannot be empty.");
        }
    }

    public static Car findCarById(int id) {
        for (int i = 0; i < carCount; i++) {
            if (cars[i].getCarId() == id) {
                return cars[i];
            }
        }
        return null;
    }

    public static Customer findCustomerById(int id ){
        for (int i = 0 ;i<customerCount;i++){
            if (customers[i].getCustomerId()==id){
                return customers[i];
            }
        }
        return null;
    }

    public static void addRegularCar(){
        if (carCount>=MAX_CARS){
            System.out.println("Error: the fleet is full, cannot add more cars.");
            return;
        }

        int id=readInt("Enter Car ID : ");
        if (findCarById(id) !=null){
            System.out.println("Error: Car ID " + id + " already exists.");
            return;
        }

        String brand = readNonEmptyString("Enter Brand: ");
        String model = readNonEmptyString("Enter Model: ");

        int year= readInt("Enter Year : ");

        if (year<1990||year>2026){
            System.out.println("Error: manufacturing year must be between 1990 and 2026.");
            return;
        }

        double price=readDouble("Enter Price per day : ");
        if (price<=0){
            System.out.println("Error: price per day must be greater than zero.");
            return;
        }
        cars[carCount++] = new Car(id, brand, model, year, price);
        System.out.println("Car added successfully with ID: " + id);
    }


    public static void addLuxuryCar(){
        if (carCount>=MAX_CARS){
            System.out.println("Error: the fleet is full, cannot add more cars.");
            return;
        }

        int id=readInt("Enter Car ID : ");

        if (findCarById(id) !=null){
            System.out.println("Error: Car ID " + id + " already exists.");
            return;
        }

        String brand = readNonEmptyString("Enter Brand: ");
        String model = readNonEmptyString("Enter Model: ");

        int year = readInt("Enter Year: ");
        if (year < 1990 || year > 2026) {
            System.out.println("Error: manufacturing year must be between 1990 and 2026.");
            return;
        }

        double price= readDouble("Enter Price per day : ");

        if (price<=0){
            System.out.println("Error: price per day must be greater than zero.");
            return;
        }

        double insurance = readDouble("Enter Insurance Fee : ");
        if (insurance<0){
            System.out.println("Error: insurance fee cannot be negative.");
            return;
        }

        cars[carCount++] = new LuxuryCar(id, brand, model, year, price, insurance);
        System.out.println("Luxury car added successfully with ID: " + id);
    }

    public static void addCustomer (){
        if (customerCount>=MAX_CUSTOMERS){
            System.out.println("Error: the customer list is full, cannot add more customers.");
            return;
        }

        int id = readInt("Enter Customer ID : ");
        if (findCustomerById(id)!=null){
            System.out.println("Error: Customer ID " + id + " already exists.");
            return;
        }

        String name = readNonEmptyString("Enter Customer Name: ");
        String phone = readNonEmptyString("Enter Phone Number: ");

        customers[customerCount++] = new Customer(id, name, phone);
        System.out.println("Customer added successfully: " + name + " (ID: " + id + ")");
    }

    public static void displayAllCars(){
        if (carCount==0){
            System.out.println("No cars in the fleet.");
            return;
        }
        for (int i =0 ;i <carCount;i++){
            System.out.println((i + 1) + ".");
            cars[i].displayInfo();
            System.out.println("---------------------");
        }
    }

    public static void displayAvailableCars(){
        int count =0;

        for (int i =0 ;i<carCount;i++){
            if (cars[i].isAvailable()){
                count++;
                System.out.println(count + ".");
                cars[i].displayInfo();
                System.out.println("---------------------");
            }
        }if (count==0){
            System.out.println("No cars are currently available.");
        }else {
            System.out.println("Total available cars: " + count);
        }
    }

    public static void rentCar(){
        int customerId=readInt("Enter Customer ID : ");
        Customer customer=findCustomerById(customerId);

        if (customer==null){
            System.out.println("Error: customer not found.");
            return;
        }
        if (customer.getRentedCarId() != -1) {
            System.out.println("Error: this customer already holds a car (Car ID: "
                    + customer.getRentedCarId() + "). Return it before renting another.");
            return;
        }

        int carId = readInt("Enter Car ID: ");
        Car car = findCarById(carId);
        if (car == null) {
            System.out.println("Error: car not found.");
            return;
        }

        if (!car.isAvailable()) {
            System.out.println("Error: this car is already rented.");
            return;
        }

        int days = readInt("Enter number of rental days: ");
        if (days <= 0) {
            System.out.println("Error: number of rental days must be greater than zero.");
            return;
        }

        if (days < car.getMinimumRentalDays()) {
            System.out.println("Error: this car requires a minimum of "
                    + car.getMinimumRentalDays() + " rental days.");
            return;
        }

        double cost = car.calculateRentalCost(days);

        car.setAvailable(false);
        customer.recordRental(car.getCarId(), days, cost);
        totalIncome += cost;

        System.out.println("---- Rental Receipt ----");
        System.out.println("Customer               : " + customer.getName());
        System.out.println("Car                    : " + car.getBrand() + " " + car.getModel());
        System.out.println("Number of Days         : " + days);
        System.out.println("Total Cost (incl. tax) : " + cost + " EGP");
    }


    static void returnCar() {
        int customerId = readInt("Enter Customer ID: ");
        Customer customer = findCustomerById(customerId);
        if (customer == null) {
            System.out.println("Error: customer not found.");
            return;
        }

        if (customer.getRentedCarId() == -1) {
            System.out.println("Error: this customer has no car to return.");
            return;
        }

        Car car = findCarById(customer.getRentedCarId());
        if (car != null) {
            car.setAvailable(true);
            System.out.println("Car returned successfully: " + car.getBrand() + " " + car.getModel());
        } else {
            System.out.println("Car returned successfully.");
        }

        customer.clearRental();
    }

    static void searchCarById() {
        int id = readInt("Enter Car ID: ");
        Car car = findCarById(id);
        if (car == null) {
            System.out.println("Car not found.");
            return;
        }
        car.displayInfo();
    }

    static void searchCarByBrand() {
        String brand = readNonEmptyString("Enter Brand: ");
        int matches = 0;
        for (int i = 0; i < carCount; i++) {
            if (cars[i].getBrand().equalsIgnoreCase(brand)) {
                matches++;
                cars[i].displayInfo();
                System.out.println("---------------------");
            }
        }
        if (matches == 0) {
            System.out.println("No car of brand \"" + brand + "\" exists.");
        } else {
            System.out.println("Total matches: " + matches);
        }
    }


    static void displayAllCustomers() {
        if (customerCount == 0) {
            System.out.println("No customers registered.");
            return;
        }
        for (int i = 0; i < customerCount; i++) {
            Customer c = customers[i];
            System.out.println((i + 1) + ".");
            System.out.println("Customer ID : " + c.getCustomerId());
            System.out.println("Name        : " + c.getName());
            System.out.println("Phone       : " + c.getPhone());

            if (c.getRentedCarId() == -1) {
                System.out.println("Current Car : None");
            } else {
                Car car = findCarById(c.getRentedCarId());
                if (car != null) {
                    System.out.println("Current Car : " + car.getBrand() + " " + car.getModel());
                } else {
                    System.out.println("Current Car : ID " + c.getRentedCarId());
                }
            }
            System.out.println("---------------------");
        }
    }

    static void displayStatistics() {
        System.out.println("---- Office Statistics ----");
        System.out.println("Total Income (from rentals) : " + totalIncome + " EGP");

        int rentedCount = 0;
        for (int i = 0; i < carCount; i++) {
            if (!cars[i].isAvailable()) {
                rentedCount++;
            }
        }
        System.out.println("Number of Rented Cars        : " + rentedCount);

        if (carCount == 0) {
            System.out.println("No cars registered yet, cannot compute price statistics.");
            return;
        }

        Car mostExpensive = cars[0];
        double totalPrice = 0;
        for (int i = 0; i < carCount; i++) {
            totalPrice += cars[i].getDailyPrice();
            if (cars[i].getDailyPrice() > mostExpensive.getDailyPrice()) {
                mostExpensive = cars[i];
            }
        }
        double average = totalPrice / carCount;

        System.out.println("Most Expensive Car           : " + mostExpensive.getBrand() + " "
                + mostExpensive.getModel() + " (" + mostExpensive.getDailyPrice() + " EGP/day)");
        System.out.println("Average Daily Price           : " + average + " EGP");
    }

    public static void main (String []args){
        printWelcomeBanner();

        boolean running = true;

        while (running) {
            printMenu();
            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    addRegularCar();
                    break;
                case 2:
                    addLuxuryCar();
                    break;
                case 3:
                    addCustomer();
                    break;
                case 4:
                    displayAllCars();
                    break;
                case 5:
                    displayAvailableCars();
                    break;
                case 6:
                    rentCar();
                    break;
                case 7:
                    returnCar();
                    break;
                case 8:
                    searchCarById();
                    break;
                case 9:
                    searchCarByBrand();
                    break;
                case 10:
                    displayAllCustomers();
                    break;
                case 11:
                    displayStatistics();
                    break;
                case 0:
                    running = false;
                    printGoodbye();
                    break;
                default:
                    System.out.println("Invalid choice. Please select a valid option from the menu.");
            }
        }
        in.close();
    }
}