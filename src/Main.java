import java.util.Scanner;
import datos.Pelicula;
import controllers.ListaPeliculas;

public class Main {
    public static void main(String[] args) {
        ListaPeliculas lista = new ListaPeliculas();
        Scanner sc = new Scanner(System.in);

        int opcion;

        do {
            System.out.println("\n--- SISTEMA DE RENTA DE PELÍCULAS ---");
            System.out.println("1. Agregar película");
            System.out.println("2. Eliminar película");
            System.out.println("3. Rentar película");
            System.out.println("4. Devolver película");
            System.out.println("5. Reportes");
            System.out.println("0. Salir");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println("Código:");
                    int c = sc.nextInt();
                    sc.nextLine();
                    System.out.println("Título:");
                    String t = sc.nextLine();
                    System.out.println("Duración:");
                    int d = sc.nextInt();
                    sc.nextLine();
                    System.out.println("Género:");
                    String g = sc.nextLine();
                    System.out.println("Cantidad disponible:");
                    int cant = sc.nextInt();

                    lista.agregar(new Pelicula(c, t, d, g, cant));
                    break;

                case 2:
                    System.out.println("Código a eliminar:");
                    lista.eliminar(sc.nextInt());
                    break;

                case 3:
                    System.out.println("Código a rentar:");
                    lista.rentar(sc.nextInt());
                    break;

                case 4:
                    System.out.println("Código a devolver:");
                    lista.devolver(sc.nextInt());
                    break;

                case 5:
                    System.out.println("1. Catálogo");
                    System.out.println("2. Rentadas");
                    System.out.println("3. Más rentadas");
                    System.out.println("4. Por género");
                    int r = sc.nextInt();
                    sc.nextLine();

                    if (r == 1) lista.mostrarCatalogo();
                    else if (r == 2) lista.mostrarRentadas();
                    else if (r == 3) lista.mostrarMasRentadas();
                    else if (r == 4) {
                        System.out.println("Género:");
                        lista.mostrarPorGenero(sc.nextLine());
                    }
                    break;
            }
        } while (opcion != 0);

        sc.close();
    }
}

