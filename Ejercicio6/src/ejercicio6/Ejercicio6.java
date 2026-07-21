package ejercicio6;
/**
 *
 * @author Cristopher Alexander Gálvez Gutiérrez
 */
public class Ejercicio6 {
    public static int obtenerNumero(){
        return (int)(Math.random()*100)+1;
    }
    public static void main(String[] args) {
        int numero;
        numero = obtenerNumero();
        System.out.println("Numero aleatorio: "+numero );
    }
}
