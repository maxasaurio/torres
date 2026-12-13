package ejerBD;
import java.util.Scanner;

public class Menu{

    private int opcion;

    public int elegir(){
        Scanner entrada = new Scanner(System.in);
        //muestra el menu, le pido que ingrese una opcion y me la retorna
        System.out.println("");//espacio en blanco
        System.out.println("\t. :.: MENU :.:");
        System.out.println("1. mostrar datos");
        System.out.println("2. ingresar datos");
        System.out.println("3. modificar datos");
        System.out.println("4. eliminar datos");
        System.out.println("5. Salir");
        System.out.print("Seleccione una opción: ");
        opcion=entrada.nextInt();
        System.out.println("");
        return opcion;
    }
}