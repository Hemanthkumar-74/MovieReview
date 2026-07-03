public class Review {

    private String userName;
    private String movieName;
    private int rating;
    private String review;

    public Review(String userName, String movieName, int rating, String review) {

        this.userName = userName;
        this.movieName = movieName;
        this.rating = rating;
        this.review = review;
    }

    public void displayReview() {

        System.out.println("----------*----------");
        System.out.println("User : " + userName);
        System.out.println("Movie : " + movieName);
        System.out.println("Rating : " + rating + "/5");
        System.out.println("Review : " + review);
    }
}