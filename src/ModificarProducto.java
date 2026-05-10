import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class ModificarProducto {

    public static void ejecutar(Scanner sc, ArrayList<Producto> listaProductos) {

        System.out.println();
        System.out.println("---------------------------------");
        System.out.println("***   Modificar un producto   ***");
        System.out.println("---------------------------------");
        System.out.println();

        int idParaModificar = -1;
        boolean idValido = false;

        // Bucle para validar el ID ( sin salir del programa si se ingresa una letra)

        while (!idValido) {

            try {

                System.out.print("Ingrese el ID del producto que desea modificar: ");

                idParaModificar = sc.nextInt();
                sc.nextLine(); // Limpio el buffer

                idValido = true;

            } catch (InputMismatchException e) {

                System.out.println("!!! Error: Ingrese un ID valido.");
                System.out.println();

                sc.nextLine(); // Limpio el buffer con el error

            }

        }

        // Busco el producto

        Producto productoParaModificar = null;

        for (Producto p : listaProductos) {

            if (p.getId() == idParaModificar) {

                productoParaModificar = p;

                break;

            }

        }

        if (productoParaModificar == null) {

            System.out.println("El producto que desea modificar no existe en el inventario");
            System.out.println();

            return;

        }

        // Si existe el producto con ese Id. pido la nueva informacion

        System.out.println("Producto a modificar: " + productoParaModificar.getNombre());
        System.out.println();
        
        // Nueva Marca

        String nuevaMarca;

        do {

            System.out.print("Ingrese la nueva marca: ");

            nuevaMarca = sc.nextLine();

            if (!Validador.esTextoValido(nuevaMarca)) 
                
                System.out.println("!!! Error: debe ingresar una marca ");

        } while (!Validador.esTextoValido(nuevaMarca));

        productoParaModificar.setMarca(nuevaMarca);

        // Nuevo Nombre

        String nuevoNombre;

        do {

            System.out.print("Ingrese el nuevo tipo de producto: ");

            nuevoNombre = sc.nextLine();

            if (!Validador.esTextoValido(nuevoNombre)) 

                System.out.println("!!! Error: debe ingresar un tipo de producto");

        } while (!Validador.esTextoValido(nuevoNombre));

        productoParaModificar.setNombre(nuevoNombre);

        // Nuevo Precio

        while (true) {

            try {

                System.out.print("Ingrese el nuevo precio: ");

                double precio = sc.nextDouble();

                if (Validador.esPrecioValido(precio)) {

                    productoParaModificar.setPrecio(precio);

                    break;

                }

                System.out.println("!!! Error: El precio no puede ser menor a cero.");

            } catch (InputMismatchException e) {

                System.out.println("!!! Error: por favor ingrese un precio valido.");
                System.out.println();

                sc.nextLine();

            }

        }

        // Nuevo stock

        while (true) {

            try {

                System.out.print("Ingrese el nuevo stock: ");

                int stock = sc.nextInt();

                if (Validador.esStockValido(stock)) {

                    productoParaModificar.setStock(stock);

                    break;

                } else

                    System.out.println ("Error: El stock no puede se menor a 0");

            } catch (InputMismatchException e) {

                System.out.println("!!! Error: Ingrese un stock valido.");
                System.out.println();

                sc.nextLine();// limpio el  del buffer

            }

        }
        
        sc.nextLine(); // limpio el buffer

        System.out.println();
        System.out.println ("El producto se ha modificado correctamente.");
        System.out.println();
        System.out.println(productoParaModificar);
        System.out.println();
        
    }

}