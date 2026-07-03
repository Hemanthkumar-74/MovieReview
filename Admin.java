import java.util.*;
public class Admin {
    public void addMovie(ArrayList<Movie> movies, Scanner sc) {
        System.out.println("Enter Movie Name");
        String name = sc.nextLine();
        sc.nextLine();

        System.out.println("Enter movie type");
        String genre = sc.nextLine();

        System.out.println("Enter Language");
        String language = sc.nextLine();

        System.out.println("Enter Release Year");
        int year = sc.nextInt();

        movies.add(new Movie(name, genre, language, year));

        System.out.println("Movie Added Successfully");
    }

    public void viewMovies(ArrayList<Movie> movies) {

        if (movies.isEmpty()) {
            System.out.println("No Movies Available");
            return;
        }

        for (Movie m : movies) {
            m.displayMovie();
        }
    }

    public void viewReviews(ArrayList<Review> reviews) {

        if (reviews.isEmpty()) {
            System.out.println("No Reviews");
            return;
        }

        for (Review r : reviews) {
            r.displayReview();
        }
    }
}