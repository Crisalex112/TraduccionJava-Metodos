package ejercicio11;
import java.util.Scanner;
/**
 *
 * @author Cristopher Alexander Gálvez Gutiérrez
 */
public class Ejercicio11 {
    public static boolean esPar(int num){
        return (num % 2)==0;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num;
        boolean par;
        System.out.println("Ingrese un numero: ");
        num = sc.nextInt();
        par = esPar(num);
        if(par){
            System.out.println("El numero "+num+" es par");
        }else{
            System.out.println("El numero "+num+" es impar");
        }
    }
}
