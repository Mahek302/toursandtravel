package Booking;

import tour.Tour;  

public class Booking 
{
    int bookingId;
    String customerName;
    Tour tour;
    static Booking[] bookings = new Booking[100];
    static int bookingCount = 0;

    // Constructor
    public Booking(String customerName, Tour tour) 
    {
        this.bookingId = bookingCount + 1;  
        this.customerName = customerName;
        this.tour = tour;
    }

    // Add a booking to the array
    public static void addBooking(String customerName, Tour tour) 
    {
        bookings[bookingCount] = new Booking(customerName, tour);
        bookingCount++;
        System.out.println("Booking added successfully for " + customerName + " on tour " + tour.getTourName());
    }

    // Method to delete a booking
    public static void deleteBooking(int bookingId) 
    {
        for (int i = 0; i < bookingCount; i++) {
            if (bookings[i] != null && bookings[i].bookingId == bookingId) 
            {
                System.out.println("Booking for " + bookings[i].customerName + " on tour " + bookings[i].tour.getTourName() + " deleted.");
                bookings[i] = null;
                return;
            }
        }
        System.out.println("Booking not found.");
    }

    // Display all bookings
    public static void displayBookings() 
    {
        System.out.println("All Bookings:");
        for (int i = 0; i < bookingCount; i++) 
        {
            if (bookings[i] != null) {
                System.out.println("Booking ID: " + bookings[i].bookingId + ", Customer: " + bookings[i].customerName +
                        ", Tour: " + bookings[i].tour.getTourName() + ", Destination: " + bookings[i].tour.getDestination() +
                        ", Price: $" + bookings[i].tour.getPrice());
            }
        }
    }
}
