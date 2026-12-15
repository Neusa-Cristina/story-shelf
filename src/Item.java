public class Item {

    private String name;
    private String genre;
    private int year;
    private double rating = 0;
    private boolean favorite = false;
    private Status status = Status.TO_WATCH;

    public Item(String name, String genre, int year){

        this.name = name;
        this.genre = genre;
        this.year = year;
    }

    public String getName() {
        return name;
    }

    public String getGenre(){
        return genre;
    }

    public int getYear(){
        return year;
    }

    public double getRating(){
        return rating;
    }

    public boolean isFavorite(){
        return favorite;
    }

    public void setRating(double rating){
        this.rating = rating;
    }

    public void setFavorite(boolean favorite){
        this.favorite = favorite;
    }

    public Status getStatus(){
        return status;
    }

    public void setStatus(Status status){
        this.status = status;
    }



}
