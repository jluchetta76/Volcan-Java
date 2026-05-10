import java.util.ArrayList;
import java.util.Scanner;
import java.util.InputMismatchException;

public class AgregarProducto {

    public static void ejecutar(Scanner sc, ArrayList<Producto> lista) {
        
        System.out.println();
        System.out.println("-------------------------------------");
        System.out.println("***   Agregar un nuevo producto   ***");
        System.out.println("-------------------------------------");
        System.out.println();

        String marca; 
        String nombre;
        double precio = -1; 
        int stock = -1;

        sc.nextLine(); // Limpio el buffer

        // Ingreso y validaciones (Marca, Nombre, Precio y Stock)

        // Marca

        do {

            System.out.print("Ingrese la marca: ");

            marca = sc.nextLine();

            if (!Validador.esTextoValido(marca)) {

                System.out.println ("!!! Error: debe ingresar una marca.");

            }

        } while (!Validador.esTextoValido(marca));

        //  Nombre

        do {

            System.out.println();
            System.out.print ("Ingrese el tipo de producto: ");

            nombre = sc.nextLine();

            if (!Validador.esTextoValido(nombre)) {

                System.out.println("!!! Error: debe ingresar un tipo de producto.");

            }

        } while (!Validador.esTextoValido(nombre));

        // Precio

        while (true) {

            try {

                System.out.println();
                System.out.print("Ingrese el precio: ");

                precio = sc.nextDouble();

                if (Validador.esPrecioValido(precio)) break; // si es correcto salgo del bucle

                System.out.println("!!! Error: El precio no puede ser menor a cero.");

            } catch (InputMismatchException e) {

                System.out.println("!!! Error: Por favor ingrese un precio valido");

                sc.nextLine(); // Limpio el buffer

            }

        }

        // Stock
        
        while (true) {

            try {

                System.out.println();
                System.out.print("Ingrese el stock: ");

                stock = sc.nextInt();

                if (Validador.esStockValido(stock)) break;

                System.out.println("!!! Error: El stock no puede se menor a 0.");

            } catch (InputMismatchException e) {

                System.out.println("!!! Error: Ingrese un stock Valido.");
                System.out.println();

                sc.nextLine();

            }

        }

        // Validados todos los ingresos instancio el objeto

        Producto nuevo = new Producto(marca, nombre, precio, stock);

        lista.add(nuevo);

        System.out.println();
        System.out.println("El producto se ha agregado correctamente");
        System.out.println();
        System.out.println(nuevo);
        System.err.println();

    }
}