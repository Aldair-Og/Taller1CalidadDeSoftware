from collections.abc import Iterable, Iterator


class Cancion:
    def __init__(self, titulo, artista):
        self.titulo = titulo
        self.artista = artista

    def __str__(self):
        return f"{self.titulo} - {self.artista}"


class PlaylistIterator(Iterator):
    def __init__(self, canciones):
        self.canciones = canciones
        self.indice = 0

    def __next__(self):
        if self.indice >= len(self.canciones):
            raise StopIteration

        cancion = self.canciones[self.indice]
        self.indice += 1
        return cancion


class Playlist(Iterable):
    def __init__(self):
        self.canciones = []

    def agregar_cancion(self, cancion):
        self.canciones.append(cancion)

    def __iter__(self):
        return PlaylistIterator(self.canciones)


playlist = Playlist()

playlist.agregar_cancion(Cancion("On Melancholy Hill", "Gorillaz"))
playlist.agregar_cancion(Cancion("Imagine", "John Lennon"))
playlist.agregar_cancion(Cancion("Billie Jean", "Michael Jackson"))


print("----- Reproduciendo playlist -----")

for cancion in playlist:
    print(cancion)


print("----- Reproducción manual -----")

iterator = iter(playlist)

primera = next(iterator)
segunda = next(iterator)

print(primera)
print(segunda)