public class Book extends Item{

    private final int pages;

    public Book (String name, String genre, int year, int pages){

        super(name, genre, year);
        this.pages = pages;

    }

    public int getPages(){
        return pages;
    }

}
