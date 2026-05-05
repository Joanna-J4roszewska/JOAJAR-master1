package pl.pjatk.JOAJAR.ENDPOINTS;

import org.apache.coyote.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pl.pjatk.JOAJAR.Enum.Category;
import pl.pjatk.JOAJAR.Enum.MovieStatus;
import pl.pjatk.JOAJAR.MOVIE.Movie;
import pl.pjatk.JOAJAR.MOVIE.MovieService;
import pl.pjatk.JOAJAR.MOVIE.MovieStorage;

import java.util.List;

@RestController
@RequestMapping("/LAB")
public class ClassesRestController {
    private final MovieService movieService;

    public ClassesRestController(MovieService movieService) { //ZAWSZE WSTRZYKUJEMY MOZG (service) DO RESTCONTROLLER
        this.movieService = movieService;
    }
    @GetMapping("/exception")
    public void throwException(){ //nie dziala bez voida poniewaz- wywolywanie endpointa = spring spodziewa sie ze bedzie work i finish wynik a runtimeexception to jest granat co natychmiastowo przerywa wykonywanie kodu-,, inaczej "ta metoda nie przesyla zadnych danych droga standardowa-",, wyłacznie do wywolania akcji
        throw new RuntimeException("tresc");
    }
 //3b
    @GetMapping("/movies")
    public ResponseEntity<List<Movie>> getMovies(){
        return ResponseEntity.ok(movieService.getMovies());
    }
  // 3c
    @GetMapping("/movies/{id}")
    public ResponseEntity<Movie> getMovieById(@PathVariable int id){
        Movie movie = movieService.findMovieById(id);
        return ResponseEntity.ok(movie);
    }
//3d
    @PostMapping("/movies1")
    public ResponseEntity<Movie> addMovie(@RequestBody Movie movie) {
        movieService.validateAndAddMovie(movie);
        return ResponseEntity.ok(movie);
    }
    //3e
    @PutMapping("/movies/{id}")
    public ResponseEntity<Movie> updateMovie(@PathVariable int id, @RequestBody Movie movie) {
        Movie updateMovie = movieService.updateMovie(id, movie);
        return ResponseEntity.ok(updateMovie);
    }
    //3f
    @DeleteMapping("/movies/{id}")
    public ResponseEntity<Void> deleteMovie(@PathVariable int id) {
        movieService.deleteMovie(id);
        return ResponseEntity.noContent().build(); //204 NO CONENT
    }

    //@GetMapping("/movies/{id}")
   // public ResponseEntity<Movie> id(@PathVariable Movie movie){
    //    return ResponseEntity.badRequest()<Movie>; //404
   // } else {                      ----------- Nie chcenmy uzywac else bo chcemy aby kontroler byl "glupi"   , a <> te nawiasy sluza do typow a nie zwracania danych sxd
   //     return ResponseEntity.ok()<Movie>;
   // }

}
