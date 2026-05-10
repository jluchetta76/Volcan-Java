import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

    // Declaracion de variables

       Scanner sc = new Scanner(System.in);
    
       int opcion = -1;

       ArrayList<Producto> listaProductos = new ArrayList<>();

    // Creacion del loop del menú

        while (opcion != 0 ) {

           // *** Menú principal ***

           System.out.println();
           System.out.println(" ----------------------------------------------"); 
           System.out.println("  ***  Sistema de Gestión Talento Tech  ***    ");
           System.out.println(" ----------------------------------------------");
           System.out.println();
           System.out.println("1.-  Agregar un producto");
           System.out.println("2.-  Buscar un producto por Id.");
           System.out.println("3.-  Modificar un producto por Id.");
           System.out.println("4.-  Eliminar un producto por Id.");
           System.out.println("5.-  Ver todos los productos");
           System.out.println("6.-  Crear un pedido");
           System.out.println("7.-  Buscar un pedido por Id.");
           System.out.println("8.-  Modificar un pedido por Id.");
           System.out.println("9.-  Eliminar un pedido por Id.");
           System.out.println("10.- Ver todos los pedidos");
           System.out.println("0.-  Salir del programa");
           System.out.println();
           System.out.print  ("Seleccione una opción del 0 al 10: " );

          
           try { //Intento leer el numero

               opcion = sc.nextInt();

               // Valido que este entre 0 - 10

               if (opcion >= 0 && opcion <= 10) {

                    
                    switch (opcion) {

                        //------------------------------------------------------------
                        case 1: 

                            AgregarProducto.ejecutar (sc, listaProductos);
                            
                            break;

                        //------------------------------------------------------------
                        case 2:
                    
                            BuscarProducto.ejecutar (sc, listaProductos);

                            break;

                        //------------------------------------------------------------
                        case 3:
                     
                            ModificarProducto.ejecutar (sc, listaProductos);

                            break;

                        //------------------------------------------------------------
                        case 4:
                
                            EliminarProducto.ejecutar (sc, listaProductos);

                            break;

                        //------------------------------------------------------------
                        case 5:
                    
                            VerProductos.ejecutar (listaProductos);

                            break;
                        
                        //------------------------------------------------------------
                        case 6:
                    
                            System.out.println (" ***   Crear un pedido   *** ");
                            System.out.println (" ");
                            System.out.println  ("     ...Proximamente...      ");
                            System.out.println("");

                            break;
                        
                        //------------------------------------------------------------
                        case 7:
                    
                            System.out.println ("\n ***   Buscar un pedido por Id. *** ");
                            System.out.println (" ");
                            System.out.println ("       ... Proximamente ...       ");
                            System.out.println ("");

                            break;

                        //------------------------------------------------------------
                        case 8:
                    
                            System.out.println ("\n ***   Modificar un pedido por Id.   *** ");
                            System.out.println (" ");
                            System.out.println ("       ...Proximamente...         ");
                            System.out.println ("");
                            break;

                        //------------------------------------------------------------
                        case 9:
                    
                            System.out.println ("\n ***   Eliminar un pedido por Id. *** ");
                            System.out.println (" ");
                            System.out.println ("          ...Proximamente... "         );
                            System.out.println ("");

                            break;

                        //------------------------------------------------------------
                        case 10:
                    
                            System.out.println ("\n ***  Ver todos los pedidos   *** ");
                            System.out.println (" ");
                            System.out.println ("        ...Proximamente...          ");
                            System.out.println ("");

                            break;
                        
                    }     
             
               } else {
                                  
                    System.out.println("!!! Error: Por favor ingrese una opcion valida.");
                    System.out.println();

               } 

           } catch (InputMismatchException e) {
                
                    System.out.println("!!! Error: Por favor ingrese una opción valida.");
                    System.out.println();
                    
                    sc.next(); // Limpieza del buffer para evitar un bucle infinito

           }

         }

         // Fin del programa

         System.out.println("El programa ha finalizado. Hasta luego...");

         // Cierre del Scanner

         sc.close();

    }

}