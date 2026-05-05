package pl.pjatk.JOAJAR.MOVIE;

import ch.qos.logback.core.BasicStatusManager;
import org.springframework.stereotype.Component;
import pl.pjatk.JOAJAR.Enum.Category;
import pl.pjatk.JOAJAR.Enum.MovieStatus;
import pl.pjatk.JOAJAR.Enum.Time;

import java.util.ArrayList;
import java.util.List;

@Component
public class MovieStorage {
    //private final ArrayList<Category> Movies = new ArrayList<>(); - czemu- filmy mam przechowywadc <Category> = <Movie> zmiana
    private final ArrayList<Movie> movies = new ArrayList<>();
    private int currentId = 1;
    public void add(Movie movie){
        movie.setId(currentId);
        currentId++;
        movies.add(movie);
    }
    public MovieStorage() {
        movies.add(new Movie(1,"(๑>◡<๑)", MovieStatus.COMING_SOON, Time.SHORT, Category.Comedy));
        movies.add(new Movie(2,"( ˶°ㅁ°) !!", MovieStatus.ARCHIVED, Time.LONG, Category.Drama));
        movies.add(new Movie(3,"❯❯❯❯", MovieStatus.AVALIBLE, Time.MID, Category.Action));
        movies.add(new Movie(4,"⚔⊹ ࣪ ˖", MovieStatus.PREMIUM, Time.LONG, Category.Adventure));

    }
    public List<Movie> getMovies() {
        return movies;
    }


}
