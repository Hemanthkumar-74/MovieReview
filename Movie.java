public class Movie {

    private String name;
    private String genre;
    private String language;
    private int year;

    public Movie( String name, String genre, String language, int year) {

        this.name = name;
        this.genre = genre;
        this.language = language;
        this.year = year;
    }

    public void displayMovie() {

        System.out.println("----------*---------");
        System.out.println("Movie Name : " + name);
        System.out.println("Genre : " + genre);
        System.out.println("Language : " + language);
        System.out.println("Release Year : " + year);
    }

    public String getName() {
        return name;
    }
}