package pl.pjatk.JOAJAR.ENDPOINTS;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    // Jednak w jednej klasie tego typu nie mozesz miec dwoch metod obslugujacych ten sam wyjatek RUNTIMEEXCEPTION ofc, zostawiamy jedna
    // @ExceptionHandler(RuntimeException.class)
    // public ResponseEntity<String> handleRuntimeException(RuntimeException ex){
    //   return  ResponseEntity.status(HttpStatus.OK).body(ex.getLocalizedMessage());
    //}
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<String> handleRuntimeException1(RuntimeException ex) {
        String message = "Exception occured on request. Exception message: " + ex.getMessage(); //dodalam to bo zwracalam samo ex.getLocalizedMessage
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ex.getLocalizedMessage());
    }
    @ExceptionHandler(MovieNotFoundException.class)
    public ResponseEntity<String> handleMovieNotFoundException(MovieNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getLocalizedMessage());
    }
}