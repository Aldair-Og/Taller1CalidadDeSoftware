# Patron de Diseño: Proxy
# Tipo: Estructural
# Lenguaje: Python

from abc import ABC, abstractmethod


class Video(ABC):

    @abstractmethod
    def reproducir(self):
        pass


class VideoReal(Video):

    def __init__(self, titulo):
        self.titulo = titulo

    def reproducir(self):
        print(f"Reproduciendo el video: {self.titulo}")


class ProxyVideo(Video):

    def __init__(self, titulo, edad_usuario):
        self.titulo = titulo
        self.edad_usuario = edad_usuario
        self.video_real = None

    def reproducir(self):

        if self.edad_usuario >= 18:

            if self.video_real is None:
                self.video_real = VideoReal(self.titulo)

            self.video_real.reproducir()

        else:
            print(f"No tienes edad suficiente para ver: {self.titulo}")


video1 = ProxyVideo("Película de terror", 20)
video1.reproducir()

video2 = ProxyVideo("Película de terror", 15)
video2.reproducir()