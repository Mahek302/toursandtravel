import customer.Customer;
import admin.Admin;
import tour.Tour;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        // Sign up the customer and admin
        System.out.println("Customer Sign Up:");
        Customer customer = Customer.signUp();

        System.out.println("\nAdmin Sign Up:");
        Admin admin = Admin.signUp();

        // Manually initialize tours
        Tour.addPredefinedTours();

        while (true) {
            System.out.println("\nWelcome to Tours and Travels Management System");
            System.out.println("1. Customer Login");
            System.out.println("2. Admin Login");
            System.out.println("3. Exit");
            int choice = sc.nextInt();
            sc.nextLine();  // consume newline

            switch (choice) 
            {
                case 1:
                    System.out.print("Enter Username: ");
                    String customerUsername = sc.next();
                    System.out.print("Enter Password: ");
                    String customerPassword = sc.next();
                    if (customer.login(customerUsername, customerPassword)) 
                    {
                        System.out.println("1. Display Tours");
                        System.out.println("2. Book a Tour");
                        int customerChoice = sc.nextInt();
                        if (customerChoice == 1) 
                        {
                            customer.displayTours();
                        } else if (customerChoice == 2) 
                        {
                            customer.bookTour();
                        }
                    }
                    break;

                case 2:
                    System.out.print("Enter Admin Username: ");
                    String adminUsername = sc.next();
                    System.out.print("Enter Admin Password: ");
                    String adminPassword = sc.next();
                    if (admin.login(adminUsername, adminPassword)) 
                    {
                        System.out.println("1. Add a Tour");
                        System.out.println("2. Delete a Tour");
                        int adminChoice = sc.nextInt();
                        if (adminChoice == 1) 
                        {
                            admin.addTour();
                        } else if (adminChoice == 2) 
                        {
                            admin.deleteTour();
                        }
                    }
                    break;

                case 3:
                    System.out.println("Exiting...");
                    System.exit(0);
            }
        }
    }
}
