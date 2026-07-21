package ejercicio5;
import java.util.Scanner;
/**
 *
 * @author Cristopher Alexander Gálvez Gutiérrez
 */
public class Ejercicio5 {
    public static void operaciones(double a, double b){
        System.out.println("Suma: "+(a+b));
        System.out.println("Resta: "+(a-b));
        System.out.println("Multiplicacion: "+(a*b));
        System.out.println("Division: "+(a/b));
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double num1,num2;
        System.out.println("Ingrese el primer numero: ");
        num1 = sc.nextDouble();
        System.out.println("Ingrese el segundo numero: ");
        num2 = sc.nextDouble();
        operaciones(num1, num2);
    }  
}
