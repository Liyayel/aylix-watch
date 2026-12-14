import java.util.ArrayList;

public class AnimeManager {
    private ArrayList<Anime> daftarAnime = new ArrayList<>();

    public void tambahAnime(Anime anime){
        daftarAnime.add(anime);
    }

    public void cariAnime(String nama){
        for(Anime anime : daftarAnime){
            if(anime.getJudul().equalsIgnoreCase(nama)){
                anime.tampilkanInfo();
            }
        }
    }
}