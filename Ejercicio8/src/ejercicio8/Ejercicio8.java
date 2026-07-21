package ejercicio8;
import java.util.Scanner;
/**
 *
 * @author Cristopher Alexander Gálvez Gutiérrez
 */
public class Ejercicio8 {
    public static double calcularArea(double b, double h){
        return b*h;
    }
    public static void main(String[] args) {
        double base, altura, area;
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese la base del rectangulo: ");
        base = sc.nextDouble();
        System.out.println("Ingrese la altura del rectangulo: ");
        altura = sc.nextDouble();
        area = calcularArea(base, altura);
        System.out.println("El area del rectangulo es: "+area);
    } 
}
