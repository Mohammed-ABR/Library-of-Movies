import java.util.*;

class Actor {
    private String name;

    public Actor(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return name;
    }
}

class Director {
    private String name;

    public Director(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return name;
    }
}

class Movie {
    private String title;
    private String genre;
    private Director director;
    private List<Actor> actors;

    public Movie(String title, String genre, Director director, List<Actor> actors) {
        this.title = title;
        this.genre = genre;
        this.director = director;
        this.actors = actors;
    }

    public String getTitle() {
        return title;
    }

    public String getGenre() {
        return genre;
    }

    public Director getDirector() {
        return director;
    }

    public List<Actor> getActors() {
        return actors;
    }

    @Override
    public String toString() {
        return "🎬 " + title + " (" + genre + ") - Directed by " + director +
                "\nActors: " + actors + "\n";
    }
}

public class MovieCatalog {
    private Map<String, Movie> movies = new HashMap<>();

    public void addMovie(Movie movie) {
        movies.put(movie.getTitle(), movie);
    }

    public void searchByGenre(String genre) {
        System.out.println("\nMovies in genre: " + genre);
        for (Movie m : movies.values()) {
            if (m.getGenre().equalsIgnoreCase(genre)) {
                System.out.println(m);
            }
        }
    }

    public void searchByDirector(String directorName) {
        System.out.println("\nMovies directed by: " + directorName);
        for (Movie m : movies.values()) {
            if (m.getDirector().getName().equalsIgnoreCase(directorName)) {
                System.out.println(m);
            }
        }
    }

    public void listMoviesByActor(String actorName) {
        System.out.println("\nMovies featuring actor: " + actorName);
        for (Movie m : movies.values()) {
            for (Actor a : m.getActors()) {
                if (a.getName().equalsIgnoreCase(actorName)) {
                    System.out.println(m);
                    break;
                }
            }
        }
    }

    public void listAllMovies() {
        System.out.println("\n--- All Movies ---");
        for (Movie m : movies.values()) {
            System.out.println(m);
        }
    }

    public static void main(String[] args) {
        MovieCatalog catalog = new MovieCatalog();

        Director nolan = new Director("Christopher Nolan");
        Director cameron = new Director("James Cameron");

        Actor dicaprio = new Actor("Leonardo DiCaprio");
        Actor bale = new Actor("Christian Bale");
        Actor winslet = new Actor("Kate Winslet");

        Movie inception = new Movie("Inception", "Sci-Fi", nolan,
                Arrays.asList(dicaprio));
        Movie darkKnight = new Movie("The Dark Knight", "Action", nolan,
                Arrays.asList(bale));
        Movie titanic = new Movie("Titanic", "Romance", cameron,
                Arrays.asList(dicaprio, winslet));

        catalog.addMovie(inception);
        catalog.addMovie(darkKnight);
        catalog.addMovie(titanic);

        catalog.listAllMovies();

        catalog.searchByGenre("Action");

        catalog.searchByDirector("Christopher Nolan");

        catalog.listMoviesByActor("Leonardo DiCaprio");
    }
}