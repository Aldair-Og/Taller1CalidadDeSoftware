
class Proyector:
    def encender(self):
        print("Proyector encendido")

    def apagar(self):
        print("Proyector apagado")


class Sonido:
    def encender(self):
        print("Sistema de sonido encendido")

    def apagar(self):
        print("Sistema de sonido apagado")


class ReproductorDVD:
    def encender(self):
        print("DVD encendido")

    def apagar(self):
        print("DVD apagado")

    def reproducir(self, pelicula):
        print(f"Reproduciendo película: {pelicula}")


class CineEnCasa:

    def __init__(self):
        self.proyector = Proyector()
        self.sonido = Sonido()
        self.dvd = ReproductorDVD()

    def ver_pelicula(self, pelicula):
        print("Preparando cine en casa...")
        self.proyector.encender()
        self.sonido.encender()
        self.dvd.encender()
        self.dvd.reproducir(pelicula)
        print("Disfruta la película")

    def terminar_pelicula(self):
        print("Apagando cine en casa...")
        self.proyector.apagar()
        self.sonido.apagar()
        self.dvd.apagar()
        print("Cine apagado")


cine = CineEnCasa()

cine.ver_pelicula("Avengers")
cine.terminar_pelicula()