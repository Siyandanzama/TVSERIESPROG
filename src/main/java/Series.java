/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

import com.mycompany.tvseriesprog.SeriesModel;
/**
 *
 * @author Siyanda
 */import java.util.ArrayList;
import java.util.Scanner;
 
public class Series {
     // ArrayList to store series
    ArrayList<SeriesModel> SeriesList = new ArrayList<>();
    Scanner input = new Scanner(System.in);

    //  Capture Series
    public void CaptureSeries() {
        SeriesModel s = new SeriesModel();

        System.out.print("Enter the series Id: ");
        s.SeriesId = input.nextLine();

        System.out.print("Enter the series name: ");
        s.SeriesName = input.nextLine();

        //  Age validation
        while (true) {
            System.out.print("Enter the series age restriction: ");
            String ageInput = input.nextLine();

            try {
                int age = Integer.parseInt(ageInput);

                if (age >= 2 && age <= 18) {
                    s.SeriesAge = ageInput;
                    break;
                } else {
                    System.out.println("You have entered an incorrect series age!!!");
                }

            } catch (NumberFormatException e) {
                System.out.println("You have entered an incorrect series age!!!");
            }
        }

        System.out.print("Enter number of episodes: ");
        s.SeriesNumberOfEpisodes = input.nextLine();

        SeriesList.add(s);

        System.out.println("Series processed successfully!!!");
    }

    // Search Series
    public void SearchSeries() {
        System.out.print("Enter the series id to search: ");
        String id = input.nextLine();

        for (SeriesModel s : SeriesList) {
            if (s.SeriesId.equals(id)) {
                System.out.println("SERIES ID: " + s.SeriesId);
                System.out.println("SERIES NAME: " + s.SeriesName);
                System.out.println("SERIES AGE RESTRICTION: " + s.SeriesAge);
                System.out.println("NUMBER OF EPISODES: " + s.SeriesNumberOfEpisodes);
                return;
            }
        }

        System.out.println("Series with Series Id: " + id + " was not found!");
    }

    //  Update Series
    public void UpdateSeries() {
        System.out.print("Enter series id to update: ");
        String id = input.nextLine();

        for (SeriesModel s : SeriesList) {
            if (s.SeriesId.equals(id)) {

                System.out.print("Enter new series name: ");
                s.SeriesName = input.nextLine();

                // Age validation again
                while (true) {
                    System.out.print("Enter new age restriction: ");
                    String ageInput = input.nextLine();

                    try {
                        int age = Integer.parseInt(ageInput);

                        if (age >= 2 && age <= 18) {
                            s.SeriesAge = ageInput;
                            break;
                        } else {
                            System.out.println("Invalid age!");
                        }

                    } catch (NumberFormatException e) {
                        System.out.println("Invalid age!");
                    }
                }

                System.out.print("Enter number of episodes: ");
                s.SeriesNumberOfEpisodes = input.nextLine();

                System.out.println("Series updated successfully!");
                return;
            }
        }

        System.out.println("Series not found!");
    }

    //  Delete Series
    public void DeleteSeries() {
        System.out.print("Enter series id to delete: ");
        String id = input.nextLine();

        for (SeriesModel s : SeriesList) {
            if (s.SeriesId.equals(id)) {

                System.out.print("Are you sure? (y to delete): ");
                String confirm = input.nextLine();

                if (confirm.equalsIgnoreCase("y")) {
                    SeriesList.remove(s);
                    System.out.println("Series with Series Id: " + id + " WAS deleted!");
                }
                return;
            }
        }

        System.out.println("Series not found!");
    }

    //  Report
    public void SeriesReport() {
        int count = 1;

        for (SeriesModel s : SeriesList) {
            System.out.println("Series " + count++);
            System.out.println("SERIES ID: " + s.SeriesId);
            System.out.println("SERIES NAME: " + s.SeriesName);
            System.out.println("SERIES AGE RESTRICTION: " + s.SeriesAge);
            System.out.println("NUMBER OF EPISODES: " + s.SeriesNumberOfEpisodes);
            System.out.println("-----------------------------------");
        }
    }

    //  Exit
    public void ExitSeriesApplication() {
        System.out.println("Exiting application...");
        System.exit(0);
    }
    //  Helper: Search by ID (returns object)
public SeriesModel findSeriesById(String id) {
    for (SeriesModel s : SeriesList) {
        if (s.SeriesId.equals(id)) {
            return s;
        }
    }
    return null;
}

//  Helper: Delete by ID
public boolean deleteSeriesById(String id) {
    for (SeriesModel s : SeriesList) {
        if (s.SeriesId.equals(id)) {
            SeriesList.remove(s);
            return true;
        }
    }
    return false;
}

//  Helper: Update by ID
public boolean updateSeriesById(String id, String name, String age, String episodes) {
    for (SeriesModel s : SeriesList) {
        if (s.SeriesId.equals(id)) {
            s.SeriesName = name;
            s.SeriesAge = age;
            s.SeriesNumberOfEpisodes = episodes;
            return true;
        }
    }
    return false;
}

//  Helper: Age validation
public boolean isValidAge(String ageInput) {
    try {
        int age = Integer.parseInt(ageInput);
        return age >= 2 && age <= 18;
    } catch (NumberFormatException e) {
        return false;
    }
}
}
    
    
    

