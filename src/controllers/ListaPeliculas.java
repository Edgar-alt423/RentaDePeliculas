package controllers;
import datos.Pelicula;

public class ListaPeliculas {

    private NodoPelicula catalogo;
    private NodoPelicula rentadas;


    public Pelicula buscar(int codigo) {
        NodoPelicula aux = catalogo;
        while (aux != null) {
            if (aux.pelicula.codigo == codigo) return aux.pelicula;
            aux = aux.siguiente;
        }
        return null;
    }

    private boolean existeEnRentadas(int codigo) {
        NodoPelicula aux = rentadas;
        while (aux != null) {
            if (aux.pelicula.codigo == codigo) return true;
            aux = aux.siguiente;
        }
        return false;
    }


    public void agregar(Pelicula p) {
        NodoPelicula nuevo = new NodoPelicula(p);
        nuevo.siguiente = catalogo;
        catalogo = nuevo;
    }

    public void eliminar(int codigo) {
        NodoPelicula ant = null, aux = catalogo;

        while (aux != null && aux.pelicula.codigo != codigo) {
            ant = aux;
            aux = aux.siguiente;
        }

        if (aux == null) {
            System.out.println("La película no existe.");
            return;
        }

        if (ant == null) catalogo = catalogo.siguiente;
        else ant.siguiente = aux.siguiente;

        System.out.println("Película eliminada.");
    }


    public void rentar(int codigo) {
        Pelicula p = buscar(codigo);

        if (p == null) {
            System.out.println("No existe la película.");
            return;
        }
        if (p.cantidadDisponible == 0) {
            System.out.println("No hay copias disponibles.");
            return;
        }

        p.cantidadDisponible--;
        p.vecesRentada++;

        if (!existeEnRentadas(codigo)) {
            NodoPelicula nuevo = new NodoPelicula(p);
            nuevo.siguiente = rentadas;
            rentadas = nuevo;
        }

        System.out.println("Película rentada con éxito.");
    }


    public void devolver(int codigo) {
        Pelicula p = buscar(codigo);
        if (p == null) {
            System.out.println("No existe la película.");
            return;
        }

        p.cantidadDisponible++;

        if (p.cantidadDisponible == 1) {
            quitarDeRentadas(codigo);
        }

        System.out.println("Película devuelta.");
    }

    private void quitarDeRentadas(int codigo) {
        NodoPelicula ant = null, aux = rentadas;

        while (aux != null && aux.pelicula.codigo != codigo) {
            ant = aux;
            aux = aux.siguiente;
        }

        if (aux != null) {
            if (ant == null) rentadas = rentadas.siguiente;
            else ant.siguiente = aux.siguiente;
        }
    }

    public void mostrarCatalogo() {
        System.out.println("\n--- Catálogo disponible ---");
        imprimirLista(catalogo);
    }

    public void mostrarRentadas() {
        System.out.println("\n--- Películas rentadas ---");
        imprimirLista(rentadas);
    }

    // Recursividad
    private void imprimirLista(NodoPelicula nodo) {
        if (nodo == null) return;
        System.out.println(nodo.pelicula);
        imprimirLista(nodo.siguiente);
    }

    // Ordenar por más rentadas (burbuja recursiva)
    public void mostrarMasRentadas() {
        System.out.println("\n--- Más rentadas ---");
        ordenarPorRentas();
        imprimirLista(catalogo);
    }

    private void ordenarPorRentas() {
        ordenarRec(catalogo);
    }

    private void ordenarRec(NodoPelicula nodo) {
        if (nodo == null || nodo.siguiente == null) return;

        NodoPelicula aux = nodo;
        while (aux.siguiente != null) {
            if (aux.pelicula.vecesRentada < aux.siguiente.pelicula.vecesRentada) {
                Pelicula tmp = aux.pelicula;
                aux.pelicula = aux.siguiente.pelicula;
                aux.siguiente.pelicula = tmp;
            }
            aux = aux.siguiente;
        }
        ordenarRec(nodo.siguiente);
    }

    public void mostrarPorGenero(String genero) {
        System.out.println("\n--- Películas del género: " + genero + " ---");
        NodoPelicula aux = catalogo;
        while (aux != null) {
            if (aux.pelicula.genero.equalsIgnoreCase(genero))
                System.out.println(aux.pelicula);
            aux = aux.siguiente;
        }
    }
}

