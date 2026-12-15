import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        Film mantis = new Film("Mantis", "Action", 2025, 145);

        ArrayList<Item> shelf = new ArrayList<>();

        shelf.add(mantis);
        System.out.println(shelf.size());
        System.out.println(shelf.get(0).getName());


        System.out.println(mantis.getName());
        System.out.println(mantis.getGenre());
        System.out.println(mantis.getYear());
        System.out.println(mantis.getDuration());

        System.out.println(mantis.getRating());
        mantis.setRating(3.5);
        System.out.println(mantis.getRating());

        System.out.println(mantis.isFavorite());
        mantis.setFavorite(true);
        System.out.println(mantis.isFavorite());

        System.out.println(mantis.getStatus());
        mantis.setStatus(Status.WATCHED);
        System.out.println(mantis.getStatus());


      Series the_originals = new Series ("The Originals", "Fantasia", 2014, 3);

        System.out.println(the_originals.getName());
        System.out.println(the_originals.getGenre());
        System.out.println(the_originals.getYear());
        System.out.println(the_originals.getSeasons());

        the_originals.setSeasons(5);
        System.out.println(the_originals.getSeasons());


        Book harryPotter = new Book("Harry Potter", "Fantasia", 2010, 356);

        shelf.add(the_originals);
        System.out.println(shelf.size());

        shelf.add(harryPotter);
        System.out.println(shelf.size());

        System.out.println(harryPotter.getName());
        System.out.println(harryPotter.getGenre());
        System.out.println(harryPotter.getYear());
        System.out.println(harryPotter.getPages());


    }
}