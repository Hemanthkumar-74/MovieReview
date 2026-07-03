import java.util.*;
public class User {
    public void searchMovie(ArrayList<Movie> movies, Scanner sc) {
        sc.nextLine();
        System.out.println("Enter Movie Name");
        String search = sc.nextLine();
        boolean found = false;
        for (Movie m : movies) {
            if (m.getName().equalsIgnoreCase(search)) {
                m.displayMovie();
                found = true;
            }
        }

        if (!found) {
            System.out.println("Movie Not Found");
        }
    }
    public void giveReview(ArrayList<Review> reviews, Scanner sc) {
        sc.nextLine();
        System.out.println("Enter Your Name");
        String name = sc.nextLine();

        System.out.println("Enter Movie Name");
        String movie = sc.nextLine();

        System.out.println("Enter Rating (1-5)");
        int rating = sc.nextInt();
        sc.nextLine();

        System.out.println("Write Review");
        String review = sc.nextLine();

        reviews.add(new Review(name, movie, rating, review));

        System.out.println("Review Added Successfully");
    }
}