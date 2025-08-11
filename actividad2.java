import java.util.Scanner;

import static java.lang.Integer.parseInt;


public class actividad2 {

    public static void main(String[] args) {
        // Crear una instancia de Scanner para leer datos desde la consola
        Scanner scanner = new Scanner(System.in);


        String nombre, edad, nacionalidad, ocupacion, salario;


        System.out.print("Ingrese el nombre ");
        nombre = scanner.nextLine();


        System.out.print("Ingrese edad ");
        edad = scanner.nextLine();


        System.out.print("Ingrese su nacionalidad ");
        nacionalidad = scanner.nextLine();

        System.out.print("Ingrese su ocupacion ");
        ocupacion = scanner.nextLine();


        System.out.print("Ingrese su salario ");
        salario = scanner.nextLine();


       double anio= 2025- parseInt(edad);



        System.out.println( "nombre :" + nombre  );
        System.out.println( "edad :" + edad  );
        System.out.println( "nacionalidad :" + nacionalidad );
        System.out.println( "ocupacion :" + ocupacion );
        System.out.println( "salario :" + salario );

        System.out.println("su año de nacimiento es  " + anio);


    }
}