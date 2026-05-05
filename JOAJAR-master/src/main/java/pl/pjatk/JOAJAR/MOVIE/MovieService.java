package pl.pjatk.JOAJAR.MOVIE;


import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;
import pl.pjatk.JOAJAR.ENDPOINTS.MovieNotFoundException;
import pl.pjatk.JOAJAR.Enum.Category;
import pl.pjatk.JOAJAR.Enum.MovieStatus;
import pl.pjatk.JOAJAR.Enum.Time;

import java.util.ArrayList;
import java.util.List;

@Service
public class MovieService {
    //Długość, dostepnosc, istnienie
    private final MovieStorage movieStorage;

    public MovieService( MovieStorage movieStorage) {
        this.movieStorage = movieStorage;
    }

    public void validateAndAddMovie(Movie movie) {

        if (movie.getMovieStatus() != MovieStatus.AVALIBLE){
            throw new RuntimeException("Film Niedostepny");
        }
        if (movie.getTime() == Time.SHORT){
            throw new RuntimeException("Za króki");
        }
        movieStorage.add(movie);
    }
    public Movie updateMovie(int id, Movie movieData) {
        Movie existingMovie = findMovieById(id);
        existingMovie.setName(movieData.getName());
        existingMovie.setCategory(movieData.getCategory());
        existingMovie.setMovieStatus(movieData.getMovieStatus());
        existingMovie.setTime(movieData.getTime());
        return existingMovie;
    }  //NOWOŚĆĆĆĆĆĆĆĆĆĆĆĆ UPDATING COS- dlatego warto se te settery ogarnac dodatkowo

    public void deleteMovie(int id) {
        Movie movieToDelete = findMovieById(id);
        movieStorage.getMovies().remove(movieToDelete);
    }
   public List<Movie> getMovies() {
        return movieStorage.getMovies();
   }

   public Movie findMovieById(int id) {
       for (Movie m : movieStorage.getMovies()) {
           if (m.getId() == id) {
               return m;
           }
       }
       throw new MovieNotFoundException(id);
   }
}
