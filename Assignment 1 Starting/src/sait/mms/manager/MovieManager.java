package sait.mms.manager;


import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

import sait.mms.problemdomain.Movie;

public class MovieManager 
{
    private ArrayList<Movie> movies = new ArrayList<>();
    private Scanner input = new Scanner(System.in);

    private final String FILE_NAME = "res/movies.txt";

    public MovieManager() 
    {
        loadMovieList();
    }

    public void displayMenu() 
    {
        int option = 0;

        while (option != 4) 
        {
            System.out.println("\nMovie Management System ");
            System.out.println("1 Add New Movie and Save ");
            System.out.println("2 Generate List of Movies Released in a Year ");
            System.out.println("3 Generate List of Random Movies ");
            System.out.println("4 Exit ");

            System.out.print("\nEnter an option: ");

            option = input.nextInt();
            input.nextLine();

            switch(option)
            {
                case 1 :
                    addMovie();
                    break;
                case 2 :
                    generateMovieListInYear();
                    break;
                case 3 :
                    generateRandomMovieList();
                    break;
                case 4: 
                    saveMovieListToFile();
                    System.out.println("Exiting program... ");
                    break;
                default:
                    System.out.println("\nInvalid option! ");
            }
        }
    }

    public void loadMovieList() 
    {
        try {
            Scanner fileInput = new Scanner(new File(FILE_NAME));

            while (fileInput.hasNextLine()) 
            {
                String line = fileInput.nextLine();
                String[] parts = line.split(",");

                int duration = Integer.parseInt(parts[0].trim());
                String title = parts[1].trim();
                int year = Integer.parseInt(parts[2].trim());

                movies.add(new Movie(duration, title, year));
            }

            fileInput.close();

        } catch (Exception e) {
            System.out.println("Error loading movie file: " + e.getMessage());
        }
    }

    public void addMovie() 
    {
        System.out.print("\nEnter duration: ");
        int duration = input.nextInt();
        input.nextLine();

        if (duration <= 0) {
            System.out.println("Duration must be positive!");
            return;
        }

        System.out.print("Enter movie title: ");
        String title = input.nextLine();

        if (title.isEmpty()) {
            System.out.println("Title cannot be empty!");
            return;
        }

        System.out.print("Enter year: ");
        int year = input.nextInt();

        if (year <= 0) {
            System.out.println("Year must be positive!");
            return;
        }

        Movie newMovie = new Movie(duration, title, year);
        movies.add(newMovie);

        saveMovieListToFile();

        System.out.println("Saving movies...");
        System.out.println("Added movie to the data file.");
    }

    public void generateMovieListInYear() 
    {
        System.out.print("\nEnter in year: ");
        int year = input.nextInt();

        int totalDuration = 0;

        System.out.println("\nMovie List");
        System.out.println("Duration\tYear\tTitle");

        for (Movie m : movies) 
        {
            if (m.getYear() == year) 
            {
                System.out.println(m);
                totalDuration += m.getDuration();
            }
        }

        System.out.println("\nTotal duration: " + totalDuration + " minutes");
    }

    public void generateRandomMovieList() 
    {
        System.out.print("\nEnter number of movies: ");
        int num = input.nextInt();

        if (num > movies.size()) 
        {
            System.out.println("Not enough movies in list!");
            return;
        }

        Collections.shuffle(movies);

        int totalDuration = 0;

        System.out.println("\nMovie List");
        System.out.println("Duration\tYear\tTitle");

        for (int i = 0; i < num; i++) 
        {
            Movie m = movies.get(i);
            System.out.println(m);
            totalDuration += m.getDuration();
        }

        System.out.println("\nTotal duration: " + totalDuration + " minutes"); 
    }

    public void saveMovieListToFile() 
    {
        try {
            PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME));

            for (Movie m : movies) 
            {
                writer.println(
                    m.getDuration() + "," +
                    m.getTitle() + "," +
                    m.getYear()
                );
            }

            writer.close();

        } catch (Exception e) {
            System.out.println("Error saving file: " + e.getMessage());
        }
    }
}
