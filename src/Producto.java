public class Producto {

// --- Declaración de variables ---

    // Variable de clase para llevar la cuenta global
    private static int contadorId = 0;

    private int id;
    private String marca;
    private String nombre;
    private double precio;
    private int stock;

/* --- Constructor ---

                 - Uso trim() para eliminar espacios.
                 - Uso toUpperCase() para poner todo en Mayuscula.

*/

 public Producto (String marca, String nombre, double precio, int stock) {

    this.id = ++ contadorId;
    this.marca = marca.trim().toUpperCase();
    this.nombre = nombre.trim().toUpperCase();
    this.precio = precio; 
    this.stock = stock;

    }

// --- Metodos ---

//  get (Acceso)


    public int getId() { return id; }
    public String getMarca() {return marca;}
    public String getNombre() { return nombre; }
    public double getPrecio() { return precio; }
    public int getStock() {return stock;}

//  Set (Modificación)

    public void setMarca(String marca)   {this.marca = marca.trim().toUpperCase();}
    public void setNombre(String nombre) { this.nombre = nombre.trim().toUpperCase();}
    public void setPrecio(double precio) { this.precio = precio; }
    public void setStock (int stock) {this.stock = stock; }

    @Override

    public String toString() {

        return " \n     DETALLE DEL PRODUCTO    " +
               " \n ----------------------------" +
               " \n ID: "          + getId() + 
               " \n MARCA: "       + getMarca() +
               " \n PRODUCTO: "    + getNombre() + 
               " \n PRECIO: $"     + getPrecio() + 
               " \n STOCK: "       + getStock() + " unidades" +
               " \n -----------------------------";

    }

}