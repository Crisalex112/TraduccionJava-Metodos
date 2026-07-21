package ejercicio2;
/**
 *
 * @author Cristopher Alexander Gálvez Gutiérrez
 */
public class Ejercicio2 {
    public static void pares(){
        for (int i=2; i<102; i+=2){
            System.out.print(i+" ");
            if(i==50){
               System.out.println("");
            }
        }
    }
    public static void main(String[] args) {
        pares();
    }
}
