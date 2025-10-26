package admin;

import tour.Tour;

import java.util.Scanner;

public class Admin {
    private String username;
    private String password;

    public Admin(String username, String password) {
        this.username = username;
        this.password = password;
    }

    // Admin login
    public boolean login(String username, String password) {
        if (this.username.equals(username) && this.password.equals(password)) {
            System.out.println("Admin login successful!");
            return true;
        }
        System.out.println("Invalid admin credentials.");
        return false;
    }

    // Admin sign-up
    public static Admin signUp() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Create Admin Username: ");
        String username = sc.nextLine();
        System.out.print("Create Admin Password: ");
        String password = sc.nextLine();
        System.out.println("Admin signed up successfully!");
        return new Admin(username, password);
    }

    // Admin can add a tour
    public void addTour() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Tour Name: ");
        String tourName = sc.nextLine();
        System.out.print("Enter Destination: ");
        String destination = sc.nextLine();
        System.out.print("Enter Price: ");
        double price = sc.nextDouble();
        Tour.addTour(tourName, destination, price);
    }

    // Admin can delete a tour
    public void deleteTour() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Tour ID to delete: ");
        int tourId = sc.nextInt();
        Tour.deleteTour(tourId);
    }
}
