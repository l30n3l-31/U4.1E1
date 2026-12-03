import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Reproductor reproductor = new Reproductor();

        List<Reproducible> playlist = new ArrayList<>();
        playlist.add(new Cancion());
        playlist.add(new Video());
        playlist.add(new Podcast());

        System.out.println("--- Iniciando reproducción de la lista ---");
        for (Reproducible item : playlist) {
            reproductor.iniciarReproduccion(item);
        }
    }
}
