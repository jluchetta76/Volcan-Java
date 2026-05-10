import java.util.ArrayList;
import java.util.Scanner;
import java.util.InputMismatchException;

public class BuscarProducto {

    public static void ejecutar (Scanner sc, ArrayList<Producto> lista) {

        System.out.println();
        System.out.println("------------------------------");
        System.out.println("***   Buscar un producto   ***");
        System.out.println("------------------------------");
        System.out.println();

        int idParaBuscar = -1;
        boolean idValido = false;

        // Valido el Id 

        while (!idValido) {

            try {

                System.out.print("Ingrese el ID del producto a buscar: ");

                idParaBuscar = sc.nextInt();
                sc.nextLine();

                idValido = true; 

            } catch (InputMismatchException e) {

                System.out.println("Error!!! Debe ingresar un Id válido.");
                System.out.println();

                sc.nextLine(); // Limpio el buffer 

            }

        }

        // Con el id validado busco el producto

        boolean productoEncontrado = false;

        for (Producto p : lista) {

            if (p.getId() == idParaBuscar) {

                System.out.println();
                System.out.println ("PRODUCTO ENCONTRADO");
                System.out.println();
                System.out.println(p);
                System.out.println();

                productoEncontrado = true;

                break;

            }

        }

        if (!productoEncontrado) {

            System.out.println();
            System.out.println("El producto que busca no existe en el inventario ");
        }
        
        System.out.println();

    }

}