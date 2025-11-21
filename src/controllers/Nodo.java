package controllers;

import datos.Pelicula;

class NodoPelicula {
    Pelicula pelicula;
    NodoPelicula siguiente;

    public NodoPelicula(Pelicula p) {
        pelicula = p;
        siguiente = null;
    }
}

