package ejercicio9;
import java.util.Scanner;
/**
 *
 * @author Cristopher Alexander Gálvez Gutiérrez
 */
public class Ejercicio9 {
    public static double calcularPromedio(double n1, double n2, double n3){
        return (n1+n2+n3)/3;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double nt1, nt2, nt3, promedio;
        System.out.println("Ingrese la nota 1: ");
        nt1= sc.nextDouble();
        System.out.println("Ingrese la nota 2: ");
        nt2= sc.nextDouble();
        System.out.println("Ingrese la nota 3: ");
        nt3= sc.nextDouble();
        promedio = calcularPromedio(nt1,nt2,nt3);
        System.out.println("PROMEDIO: "+promedio);
        if (promedio>=7){
            System.out.println("Aprobado.");
        }
    }
}
