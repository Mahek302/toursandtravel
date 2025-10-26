package customer;

import tour.Tour;


import java.util.Scanner;

public class Customer 
{
    String name;
    String username;
    String password;

    public Customer(String name, String username, String password) 
    {
        this.name = name;
        this.username = username;
        this.password = password;
    }

    // Customer login
    public boolean login(String username, String password) 
    {
        if (this.username.equals(username) && this.password.equals(password)) 
        {
            System.out.println("Customer login successful!");
            return true;
        }
        System.out.println("Invalid customer credentials.");
        return false;
    }

    // Customer sign-up
    public static Customer signUp() 
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your Name: ");
        String name = sc.next();
        System.out.print("Create Username: ");
        String username = sc.next();
        System.out.print("Create Password: ");
        String password = sc.next();
        System.out.println("Customer signed up successfully!");
        return new Customer(name, username, password);
    }

    // Display tours
    public void displayTours() 
    {
        Tour.displayTours();
    }

    
}
