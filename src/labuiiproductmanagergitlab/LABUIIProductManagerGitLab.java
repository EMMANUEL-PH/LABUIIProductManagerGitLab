package labuiiproductmanagergitlab;

/**
 *
 * Emmanuel Ponce Humildad
 */
public class LABUIIProductManagerGitLab {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Producto producto = new Producto("Monitor",3500);
        producto.imprimirInformacion();
        
        double nuevoPrecio = producto.calcularDescuento(15);
        System.out.println("Precio con 15% descuento : $" + nuevoPrecio);
    }
    
}
