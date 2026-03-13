import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

class Cancion {

    private String titulo;
    private String artista;

    public Cancion(String titulo, String artista) {
        this.titulo = titulo;
        this.artista = artista;
    }

    @Override
    public String toString() {
        return titulo + " - " + artista;
    }
}

class Playlist implements Iterable<Cancion> {

    private List<Cancion> canciones = new ArrayList<>();

    public void agregarCancion(Cancion cancion) {
        canciones.add(cancion);
    }

    @Override
    public Iterator<Cancion> iterator() {
        return canciones.iterator();
    }
}

public class PlaylistIteratorExample {

    public static void main(String[] args) {

        Playlist playlist = new Playlist();

        playlist.agregarCancion(new Cancion("On Melancholy Hill", "Gorillaz"));
        playlist.agregarCancion(new Cancion("Imagine", "John Lennon"));
        playlist.agregarCancion(new Cancion("Billie Jean", "Michael Jackson"));

        System.out.println("----- Reproduciendo playlist -----");

        for (Cancion c : playlist) {
            System.out.println(c);
        }

        System.out.println("----- Reproducción manual -----");

        Iterator<Cancion> iterator = playlist.iterator();

        Cancion primera = iterator.next();
        Cancion segunda = iterator.next();

        System.out.println(primera);
        System.out.println(segunda);
    }
}