
class Proyector {

    public void encender() {
        System.out.println("Proyector encendido");
    }

    public void apagar() {
        System.out.println("Proyector apagado");
    }
}

class Sonido {

    public void encender() {
        System.out.println("Sistema de sonido encendido");
    }

    public void apagar() {
        System.out.println("Sistema de sonido apagado");
    }
}

class ReproductorDVD {

    public void encender() {
        System.out.println("DVD encendido");
    }

    public void apagar() {
        System.out.println("DVD apagado");
    }

    public void reproducir(String pelicula) {
        System.out.println("Reproduciendo película: " + pelicula);
    }
}

class CineEnCasa {

    private Proyector proyector;
    private Sonido sonido;
    private ReproductorDVD dvd;

    public CineEnCasa() {
        proyector = new Proyector();
        sonido = new Sonido();
        dvd = new ReproductorDVD();
    }

    public void verPelicula(String pelicula) {
        System.out.println("Preparando cine en casa...");
        proyector.encender();
        sonido.encender();
        dvd.encender();
        dvd.reproducir(pelicula);
        System.out.println("Disfruta la película");
    }

    public void terminarPelicula() {
        System.out.println("Apagando cine en casa...");
        proyector.apagar();
        sonido.apagar();
        dvd.apagar();
        System.out.println("Cine apagado");
    }
}

public class CineFacade {

    public static void main(String[] args) {

        CineEnCasa cine = new CineEnCasa();

        cine.verPelicula("Avengers");
        cine.terminarPelicula();
    }
}