package ejercicio10;
import java.util.Scanner;
/**
 *
 * @author Cristopher Alexander Gálvez Gutiérrez
 */
public class Ejercicio10 {
    public static int mayor(int a, int b){
        if (a>b){
            return a;
        }else{
            return b;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n1, n2, mayor;
        System.out.println("Ingrese el primer numero: ");
        n1= sc.nextInt();
        System.out.println("Ingrese el segundo numero: ");
        n2= sc.nextInt();
        mayor = mayor(n1,n2);
        System.out.println("El mayor es: "+mayor);
    }
}
