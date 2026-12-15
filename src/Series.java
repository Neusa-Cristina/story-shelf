public class Series extends Item{

    private int seasons;

    public Series (String name, String genre, int year, int seasons){

        super(name, genre, year);
        this.seasons = seasons;
    }

      public int getSeasons(){
        return seasons;

    }

    public void setSeasons(int seasons){
        this.seasons = seasons;
    }

}
