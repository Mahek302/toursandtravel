package tour;

public class Tour 
{
    int tourId;
    String tourName;
    String destination;
    double price;

    static Tour[] tours = new Tour[100];
    
    static int tourCount = 0;

    // Constructor
    public Tour(String tourName, String destination, double price) 
    {
        this.tourId = tourCount + 1;  // Assigns a unique tour ID
        this.tourName = tourName;
        this.destination = destination;
        this.price = price;
    }

    // Add a tour to the array
    public static void addTour(String tourName, String destination, double price) 
    {
        tours[tourCount] = new Tour(tourName, destination, price);
        tourCount++;
        System.out.println("Tour added successfully.");
    }

    // Method to delete a tour
    public static void deleteTour(int tourId) 
    {
        for (int i = 0; i < tourCount; i++) 
        {
            if (tours[i] != null && tours[i].tourId == tourId) 
            {
                System.out.println("Tour " + tours[i].tourName + " deleted.");
                tours[i] = null;
                return;
            }
        }
        System.out.println("Tour not found.");
    }

    // Display all available tours
    public static void displayTours() 
    {
        System.out.println("Available Tours:");
        for (int i = 0; i < tourCount; i++) 
        {
            if (tours[i] != null) {
                System.out.println("ID: " + tours[i].tourId + ", Name: " + tours[i].tourName +
                        ", Destination: " + tours[i].destination + ", Price: $" + tours[i].price);
            }
        }
    }

    // Add some predefined tours to the array
    public static void addPredefinedTours() 
    {
        addTour("Safari Adventure", "Kenya", 1500.00);
        addTour("Historical Europe", "France, Italy, Germany", 2500.00);
        addTour("Beach Paradise", "Maldives", 2000.00);
        addTour("Mountain Trekking", "Nepal", 1200.00);
        addTour("City Lights", "New York", 1800.00);
    }
}
