import java.util.Scanner;

import static java.lang.Double.parseDouble;
import static java.lang.Integer.parseInt;


public class runner {


    public static void main(String[] args) {
        // Crear una instancia de Scanner para leer datos desde la consola
        Scanner scanner = new Scanner(System.in);
        // Pedir al usuario que ingrese un

        int califacion_uno;
        int califacion_dos;
        int califacion_tres;


        System.out.print("Ingrese su primera calificacion ");
        califacion_uno = scanner.nextInt();



        System.out.print("Ingrese su segunda calificacion ");
        califacion_dos = scanner.nextInt();



        System.out.print("Ingrese su tercera calificacion ");
        califacion_tres = scanner.nextInt();

        double promedio =  (califacion_uno + califacion_dos + califacion_tres)/3;



        System.out.print("su nota es " +promedio);

    }
}
