package project;

	import java.util.Scanner;

	public class RentalManager {
	    private static final int MAX = 100;
	    static vehicle[] vehicles = new vehicle[MAX];
	    static customer[] customers = new customer[MAX];
	    static int vehicleCount = 0;
	    static int customerCount = 0;
	    static int totalRentals = 0;

	    public static boolean addVehicle(vehicle v) {
	        if (v == null) {
	            System.out.println("Error: Invalid vehicle.");
	            return false;
	        }
	        if (vehicleCount >= MAX) {
	            System.out.println("Error: Vehicle storage is full.");
	            return false;
	        }
	        if (findVehicle(v.getID()) != null) {
	            System.out.println("Error: Vehicle ID " + v.getID() + " already exists.");
	            return false;
	        }
	        vehicles[vehicleCount++] = v;
	        return true;
	    }
	    public static boolean addCustomer(customer c) {
	        if (c == null) {
	            System.out.println("Error: Invalid customer.");
	            return false;
	        }
	        if (customerCount >= MAX) {
	            System.out.println("Error: Customer storage is full.");
	            return false;
	        }
	        if (findCustomer(c.getCustomerID()) != null) {
	            System.out.println("Error: Customer ID " + c.getCustomerID() + " already exists.");
	            return false;
	        }
	        customers[customerCount++] = c;
	        return true;
	    }
	    public static vehicle findVehicle(String id) {
	        for (int i = 0; i < vehicleCount; i++) {
	            if (vehicles[i].getID().equalsIgnoreCase(id)) {
	                return vehicles[i];
	            }
	        }
	        return null;
	    }
	    public static customer findCustomer(String id) {
	        for (int i = 0; i < customerCount; i++) {
	            if (customers[i].getCustomerID().equalsIgnoreCase(id)) {
	                return customers[i];
	            }
	        }
	        return null;
	    }

	    public static void listVehicles() {
	        System.out.println("--- Vehicle List ---");
	        if (vehicleCount == 0) {
	            System.out.println("No vehicles available.");
	            return;
	        }
	        for (int i = 0; i < vehicleCount; i++) {
	            System.out.println(vehicles[i]); 
	        }
	    }

	    public static void listCustomers() {
	        System.out.println("--- Customer List ---");
	        if (customerCount == 0) {
	            System.out.println("No customers registered.");
	            return;
	        }
	        for (int i = 0; i < customerCount; i++) {
	            System.out.println(customers[i]); 
	        }
	    }

	    public static void rentVehicle(Scanner in) {
	        System.out.print("Enter Vehicle ID to rent: ");
	        String vId = in.nextLine().trim();

	        vehicle v = findVehicle(vId);
	        if (v == null) {
	            System.out.println("Error: Vehicle " + vId + " not found.");
	            return;
	        }
	        if (v.isRented()) {
	            System.out.println("Error: Vehicle " + v.getID() + " is already rented by customer "
	                    + v.getRentedby().getCustomerID() + ".");
	            return;
	        }

	        System.out.print("Enter Customer ID: ");
	        String cId = in.nextLine().trim();

	        customer c = findCustomer(cId);
	        if (c == null) {
	            System.out.println("Error: Customer " + cId + " not found.");
	            return;
	        }

	        System.out.print("Enter number of days: ");
	        int days;
	        try {
	            days = Integer.parseInt(in.nextLine().trim());
	        } catch (NumberFormatException e) {
	            System.out.println("Error: Number of days must be a valid integer.");
	            return;
	        }
	        if (days <= 0) {
	            System.out.println("Error: Number of days must be greater than zero.");
	            return;
	        }

	        v.rent(days, c);   
	        totalRentals++;

	        System.out.println("Vehicle " + v.getID() + " rented successfully to " + c.getCustomerName() + ".");
	        System.out.println("Total Price = " + v.calculatePrice(days)); 
	    }

	    public static void returnVehicle(Scanner in) {
	        System.out.print("Enter Vehicle ID to return: ");
	        String vId = in.nextLine().trim();

	        vehicle v = findVehicle(vId);
	        if (v == null) {
	            System.out.println("Error: Vehicle " + vId + " not found.");
	            return;
	        }
	        if (!v.isRented()) {
	            System.out.println("Error: Vehicle " + v.getID() + " is not currently rented.");
	            return;
	        }

	        v.returnVehicle();
	        System.out.println("Vehicle " + v.getID() + " returned successfully.");
	    }

	    public static int getTotalRentals() {
	        return totalRentals;
	    }
	}