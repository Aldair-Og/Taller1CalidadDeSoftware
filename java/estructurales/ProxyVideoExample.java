
interface Video {
    void reproducir();
}

class VideoReal implements Video {

    private String titulo;

    public VideoReal(String titulo) {
        this.titulo = titulo;
    }

    @Override
    public void reproducir() {
        System.out.println("Reproduciendo el video: " + titulo);
    }
}

class ProxyVideo implements Video {

    private String titulo;
    private int edadUsuario;
    private VideoReal videoReal;

    public ProxyVideo(String titulo, int edadUsuario) {
        this.titulo = titulo;
        this.edadUsuario = edadUsuario;
    }

    @Override
    public void reproducir() {

        if (edadUsuario >= 18) {

            if (videoReal == null) {
                videoReal = new VideoReal(titulo);
            }

            videoReal.reproducir();

        } else {
            System.out.println("No tienes edad suficiente para ver: " + titulo);
        }
    }
}

public class ProxyVideoExample {

    public static void main(String[] args) {

        Video video1 = new ProxyVideo("Pelicula de terror", 20);
        video1.reproducir();

        Video video2 = new ProxyVideo("Pelicula de terror", 15);
        video2.reproducir();
    }
}