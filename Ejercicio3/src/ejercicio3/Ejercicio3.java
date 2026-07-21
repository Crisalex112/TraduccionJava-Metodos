package ejercicio3;
import java.util.Scanner;
/**
 *
 * @author Cristopher Alexander Gálvez Gutiérrez
 */
public class Ejercicio3 {
    public static void saludar(String nombre){
        System.out.print("Bienvenido "+nombre+".");
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String nombre;
        System.out.println("Ingrese su nombre: ");
        nombre = sc.nextLine();
        saludar(nombre);
    }
}
