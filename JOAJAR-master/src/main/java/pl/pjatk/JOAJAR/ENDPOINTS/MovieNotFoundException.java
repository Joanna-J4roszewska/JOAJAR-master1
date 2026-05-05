package pl.pjatk.JOAJAR.ENDPOINTS;

public class MovieNotFoundException extends RuntimeException {
    public MovieNotFoundException(int id) {
        super("Film o ID " + id + " nie istnieje");
    }
}
