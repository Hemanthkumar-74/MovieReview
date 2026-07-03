import java.util.*;
public class Main {
    public static void main(String[] args) {
        ArrayList<Movie> movies = new ArrayList<>();
        ArrayList<Review> reviews = new ArrayList<>();

        Scanner sc = new Scanner(System.in);

        Admin admin = new Admin();
        User user = new User();
        while (true) {
            System.out.println("\n---------MOVIE REVIEW SYSTEM --------");
            System.out.println("1. Admin");
            System.out.println("2. User");
            System.out.println("3. Exit");
            System.out.println("---------*---------------");
            int choice = sc.nextInt();
            int option;
            switch (choice) {
                case 1:
                    do {
                        System.out.println("\n--- ADMIN MENU ---");
                        System.out.println("1. Add Movie");
                        System.out.println("2. View Movies");
                        System.out.println("3. View Reviews");
                        System.out.println("4. Back");
                        System.out.println("------------*------------");
                        option = sc.nextInt();
                        switch (option) {
                            case 1:
                                admin.addMovie(movies, sc);
                                break;
                            case 2:
                                admin.viewMovies(movies);
                                break;
                            case 3:
                                admin.viewReviews(reviews);
                                break;
                        }
                    } while (option != 4);
                    break;
                case 2:
                    do {
                        System.out.println("\n--- USER MENU ---");
                        System.out.println("1. View Movies");
                        System.out.println("2. Search Movie");
                        System.out.println("3. Give Review");
                        System.out.println("4. Back");
                        System.out.println("----------*------------");
                        option = sc.nextInt();
                        switch (option) {
                            case 1:
                                admin.viewMovies(movies);
                                break;

                            case 2:
                                user.searchMovie(movies, sc);
                                break;

                            case 3:
                                user.giveReview(reviews, sc);
                                break;

                        }

                    } while (option != 4);

                    break;

                case 3:
                    System.out.println("Thank You");
                    return;
            }
        }
    }
}