public class Anime {

    private String judul;
    private double rating;

    public Anime(String judul, double rating) {
        this.judul = judul;
        this.rating = rating;
    }

    public String getJudul() {
        return judul;
    }

    public void tampilkanInfo() {
        System.out.println(judul + " - " + rating);
    }

    public boolean ratingTinggi() {
        return rating >= 8;
    }
}