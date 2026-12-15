public class Film extends Item {

    private int duration;

    public Film(String name, String genre, int year, int duration){

        super(name, genre, year);
        this.duration = duration;
    }

    public int getDuration(){
        return duration;
    }



}
