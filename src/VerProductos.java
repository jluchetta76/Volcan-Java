import java.util.ArrayList;

public class VerProductos {

    public static void ejecutar (ArrayList<Producto> lista) {

        System.out.println();
        System.out.println ("--------------------------------");
        System.out.println ("***   LISTADO DE PRODUCTOS   ***");
        System.out.println ("--------------------------------");
        System.out.println();

        // Si la lista esta vacia

        if (lista.isEmpty()) {

            System.out.println("\n El inventario está vacío.");
            System.out.println();

        } else {

        // sino, recorro la lista 

            for (Producto p : lista) {

                System.out.println (p.toString());

            }

            System.err.println("");
            System.out.println("\n >>> Total de productos: " + lista.size());
            System.out.println("");

        }

        System.out.println("--------------------------------------------");
        System.out.println();

    }

}