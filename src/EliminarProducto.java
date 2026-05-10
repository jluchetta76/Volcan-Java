import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class EliminarProducto {

    public static void ejecutar(Scanner sc, ArrayList<Producto> listaProductos) {

        System.out.println();
        System.out.println("---------------------------------");
        System.out.println("***   Eliminar un producto    ***");
        System.out.println("---------------------------------");
        System.out.println();

        try {

              System.out.print("Ingrese el ID del producto que desea eliminar: ");

              int idParaEliminar = sc.nextInt();
              sc.nextLine(); 

              Producto productoParaEliminar = null;

              // Busco el producto 

              for (Producto p : listaProductos) {

                if (p.getId() == idParaEliminar) {

                    productoParaEliminar = p;

                    break;

                }

              }

              // Si existe lo borro

              if (productoParaEliminar != null) {
                
                listaProductos.remove(productoParaEliminar);
                
                System.out.println();
                System.out.println(" El producto ha sido eliminado correctamente.");
                System.out.println();
                System.out.println(productoParaEliminar);
                System.out.println();

              } else {

                System.out.println("El producto que desea eliminar no existe ");
                System.out.println();

              }

        } catch (InputMismatchException e) {
                
                System.out.println ("Error!!! Ingrese un numero valido");
                System.out.println();
                sc.next(); 

        }

    }
    
}
