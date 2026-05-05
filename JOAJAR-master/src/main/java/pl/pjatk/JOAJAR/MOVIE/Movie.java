package pl.pjatk.JOAJAR.MOVIE;

//1.usuniecie component
//2. Dodanie konstruktora bezargumentowego
//3. Dodanie setterow, opcjonalne sa ale przydatne

import pl.pjatk.JOAJAR.Enum.Category;
import pl.pjatk.JOAJAR.Enum.MovieStatus;
import pl.pjatk.JOAJAR.Enum.Time;

public class Movie {
   private  MovieStatus movieStatus;
   private  Time time;
   private  Category category;
   private int id;
   private String name;
   private String author;

   public Movie() {

   }
   public Movie(int id, String name, MovieStatus movieStatus, Time time, Category category) {
      this.id = id;
      this.name = name;
      this.movieStatus = movieStatus;
      this.time = time;
      this.category = category;
   }

   public int getId(){
      return id;
   }

   public String getName(){
      return name;
   }
   public MovieStatus getMovieStatus(){
      return movieStatus;
   }
   public Time getTime(){
   return time;
   }
   public Category getCategory(){
      return category;
   }
   public void setCategory(Category category){
      this.category = category;
   }
   public void setMovieStatus(MovieStatus movieStatus){
      this.movieStatus = movieStatus;
   }
   public void setTime(Time time){
      this.time = time;
   }

   public void setId(int id){
      this.id = id;
   }
   public void setName(String name){
      this.name = name;
   }

  // public void add(Movie movie) { ta metoda nie powinna sie tu znajdowac- powinna byc w Storage badz tam Service, Movie to tylko dane

}
