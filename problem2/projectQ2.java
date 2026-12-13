package project;

import java.util.Scanner;

public class projectQ2 {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
        int choice;

        do {
            System.out.println("========== Vehicle Rental System ==========");
            System.out.println("1. Add new Car");
            System.out.println("2. Add new Bike");
            System.out.println("3. Add new Bus");
            System.out.println("4. Add new Customer");
            System.out.println("5. List all vehicles");
            System.out.println("6. List all customers");
            System.out.println("7. Rent a vehicle");
            System.out.println("8. Return a vehicle");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");

            while (!input.hasNextInt()) {
                System.out.println("Invalid input. Please enter a number.");
                input.next();
                System.out.print("Choose an option: ");
            }
            choice = input.nextInt();
            input.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter Car Id: ");
                    String carId = input.nextLine().trim();
                    System.out.print("Enter Model: ");
                    String carModel = input.nextLine().trim();
                    System.out.print("Enter Base Price per Day: ");
                    double carPrice = input.nextDouble();
                    System.out.print("Enter Number of Seats: ");
                    int seats = input.nextInt();
                    input.nextLine();

                    vehicle newCar = new car(carId, carModel, carPrice, seats);
                    RentalManager.addVehicle(newCar);
                    break;

                case 2:
                    System.out.print("Enter Bike Id: ");
                    String bikeId = input.nextLine().trim();
                    System.out.print("Enter Model: ");
                    String bikeModel = input.nextLine().trim();
                    System.out.print("Enter Base Price per Day: ");
                    double bikePrice = input.nextDouble();
                    input.nextLine();

                    vehicle newBike = new bike(bikeId, bikeModel, bikePrice);
                    RentalManager.addVehicle(newBike);
                    break;

                case 3:
                    System.out.print("Enter Bus Id: ");
                    String busId = input.nextLine().trim();
                    System.out.print("Enter Model: ");
                    String busModel = input.nextLine().trim();
                    System.out.print("Enter Base Price per Day: ");
                    double busPrice = input.nextDouble();
                    System.out.print("Enter Capacity: ");
                    int capacity = input.nextInt();
                    input.nextLine();

                    vehicle newBus = new bus(busId, busModel, busPrice, capacity);
                    RentalManager.addVehicle(newBus);
                    break;

                case 4:
                    System.out.print("Enter Customer Id: ");
                    String custId = input.nextLine().trim();
                    System.out.print("Enter Customer Name: ");
                    String custName = input.nextLine().trim();
                    System.out.print("Enter Customer Phone: ");
                    int custPhone = input.nextInt();

                    customer newCustomer = new customer(custId, custName, custPhone);
                    RentalManager.addCustomer(newCustomer);
                    break;

                case 5:
                    RentalManager.listVehicles();
                    break;

                case 6:
                    RentalManager.listCustomers();
                    break;

                case 7:
                    RentalManager.rentVehicle(input);
                    break;

                case 8:
                    RentalManager.returnVehicle(input);
                    break;

                case 0:
                    System.out.println("Exiting system... Goodbye!");
                    break;

                default:
                    System.out.println("Invalid option. Please try again.");
            }

            if (choice != 0) {
                System.out.println("--------------------------------------------");
            }
        } while (choice != 0);

	}

}
