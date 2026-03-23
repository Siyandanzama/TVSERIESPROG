/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Siyanda
 *///
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class MainApp {
    // Series class: represents a single TV series
   public static class Series {
        private final String id;    
        // Unique series ID
        private String name;        
        // Name of the series
        private int ageRestriction;  
        // Age restriction for viewers
        private int numEpisodes;    
        // Total number of episodes

        // Constructor to create a new Series object
        public Series(String id, String name, int ageRestriction, int numEpisodes) {
            this.id = id;
            this.name = name;
            this.ageRestriction = ageRestriction;
            this.numEpisodes = numEpisodes;
        }

        // Getters: allow access to private fields
        public String getId() { return id; }
        public String getName() { return name; }
        public int getAgeRestriction() { return ageRestriction; }
        public int getNumEpisodes() { return numEpisodes; }

        // Setters: allow updating private fields
        public void setName(String name) { this.name = name; }
        public void setAgeRestriction(int ageRestriction) { this.ageRestriction = ageRestriction; }
        public void setNumEpisodes(int numEpisodes) { this.numEpisodes = numEpisodes; }
    }

    // SeriesManager class: handles collection of series and operations
  public  static class SeriesManager {
        private final List<Series> seriesList;  

        public SeriesManager() {
            this.seriesList = new ArrayList<>();
        }

        // Add a new series to the list
        public void addSeries(Series series) {
            seriesList.add(series);
        }

        // Find a series by its ID
        public Series findById(String id) {
            return seriesList.stream()
                    .filter(s -> s.getId().equals(id))
                    .findFirst()
                    .orElse(null); 
//Return null if not found
        }

        // Update series information by ID
        public boolean updateSeries(String id, String newName, int newAge, int newEpisodes) {
            Series series = findById(id);
            if (series != null) {
                series.setName(newName);
                series.setAgeRestriction(newAge);
                series.setNumEpisodes(newEpisodes);
                return true; // Update successful
            }
            return false; // Series not found
        }

        // Delete a series by ID
        public boolean deleteSeries(String id) {
            Series series = findById(id);
            if (series != null) {
                seriesList.remove(series);
                return true; // Deletion successful
            }
            return false; // Series not found
        }

        // Check if the age restriction is valid (between 13 and 21)
        public boolean isAgeValid(int age) {
            return age >= 13 && age <= 21;
        }

       
        public List<Series> getAllSeries() {
            return seriesList;
        }
    }
   


   public static void main(String[] args) {

 //  Main method: handles user interaction 
        Scanner input = new Scanner(System.in);
        // Scanner to read user input
        SeriesManager manager = new SeriesManager(); 

// Create manager to handle series operations

        int option; 
// User menu choice
        do {
            printMenu();         
            // Display the menu
            option = input.nextInt();
            input.nextLine();      
            // Consume newline left after nextInt()

            // Handle menu options
            switch (option) {
                case 1 -> addSeries(manager, input);      
                // Add a new series
                case 2 -> searchSeries(manager, input);   
                // Search for a series
                case 3 -> updateSeries(manager, input);   
                
                 // Update a series
                case 4 -> deleteSeries(manager, input);  
                // Delete a series
                case 5 -> validateAge(manager, input); 
                // Validate age restriction
                case 0 -> System.out.println("Goodbye!"); 
                // Exit the program
                default -> System.out.println("Invalid option. Try again.");
            }
        } while (option != 0); // Repeat until user chooses to exit
    }

    // Print the main menu
    private static void printMenu() {
        System.out.println("\n===== TV Series Management =====");
        System.out.println("1. Add Series");
        System.out.println("2. Search Series");
        System.out.println("3. Update Series");
        System.out.println("4. Delete Series");
        System.out.println("5. Validate Age Restriction");
        System.out.println("0. Exit");
        System.out.print("Choose an option: ");
    }

    // Add a new series 
    private static void addSeries(SeriesManager manager, Scanner input) {
        System.out.print("Enter series ID: ");
        String id = input.nextLine();
        System.out.print("Enter series name: ");
        String name = input.nextLine();
        System.out.print("Enter age restriction: ");
        int age = input.nextInt();
        System.out.print("Enter number of episodes: ");
        int episodes = input.nextInt();
        input.nextLine(); // Consume newline

        // Create a new Series object and add it
        manager.addSeries(new Series(id, name, age, episodes));
        System.out.println("Series added successfully.");
    }

    //  Search for a series by ID 
    private static void searchSeries(SeriesManager manager, Scanner input) {
        System.out.print("Enter series ID to search: ");
        String id = input.nextLine();
        Series series = manager.findById(id);
        if (series != null) {
            System.out.println("\n--- Series Details ---");
            System.out.println("ID: " + series.getId());
            System.out.println("Name: " + series.getName());
            System.out.println("Age Restriction: " + series.getAgeRestriction());
            System.out.println("Episodes: " + series.getNumEpisodes());
        } else {
            System.out.println("Series not found.");
        }
    }

    //  Update a series 
    private static void updateSeries(SeriesManager manager, Scanner input) {
        System.out.print("Enter series ID to update: ");
        String id = input.nextLine();
        System.out.print("Enter new name: ");
        String name = input.nextLine();
        System.out.print("Enter new age restriction: ");
        int age = input.nextInt();
        System.out.print("Enter new number of episodes: ");
        int episodes = input.nextInt();
        input.nextLine(); // Consume newline

        if (manager.updateSeries(id, name, age, episodes)) {
            System.out.println("Series updated successfully.");
        } else {
            System.out.println("Series not found.");
        }
    }

    //  Delete a series 
    private static void deleteSeries(SeriesManager manager, Scanner input) {
        System.out.print("Enter series ID to delete: ");
        String id = input.nextLine();
        if (manager.deleteSeries(id)) {
            System.out.println("Series deleted successfully.");
        } else {
            System.out.println("Series not found.");
        }
    }

    // Validate an age restriction
    private static void validateAge(SeriesManager manager, Scanner input) {
        System.out.print("Enter age restriction to validate: ");
        int age = input.nextInt();
        if (manager.isAgeValid(age)) {
            System.out.println("Age restriction is valid.");
        } else {
            System.out.println("Age restriction is invalid (13-21).");
        }
    }
}
       
   

        
    

    

    

      
        

       
 
    

