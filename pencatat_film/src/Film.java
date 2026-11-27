
public class Film {

    private int id;
    private String judul;
    private String genre;
    private double rating;

    public Film(int id, String judul,
                String genre, double rating) {

        this.id = id;
        this.judul = judul;
        this.genre = genre;
        this.rating = rating;
    }

    public Film(String judul,
                String genre, double rating) {

        this.judul = judul;
        this.genre = genre;
        this.rating = rating;
    }

    public int getId() {
        return id;
    }

    public String getJudul() {
        return judul;
    }

    public String getGenre() {
        return genre;
    }

    public double getRating() {
        return rating;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setJudul(String judul) {
        this.judul = judul;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }
}