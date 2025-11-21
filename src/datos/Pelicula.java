package datos;

public class Pelicula {
    public int codigo;
    String titulo;
    int duracion;
    public String genero;
    public int cantidadDisponible;
    public int vecesRentada;

    public Pelicula(int codigo, String titulo, int duracion, String genero, int cantidadDisponible) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.duracion = duracion;
        this.genero = genero;
        this.cantidadDisponible = cantidadDisponible;
        this.vecesRentada = 0;
    }

    @Override
    public String toString() {
        return " " + codigo + " " + titulo + " " + genero + ", " + duracion + " min)"
                + " Disp: " + cantidadDisponible + " Rentas: " + vecesRentada;
    }
}
