package ejerBD;

public class Main{
    public static void main(String[]args){
        //llamamos a los metodos de las clases menu, leer, ingresar, modificar y eliminar
        Menu menu = new Menu();
        Leer leer = new Leer();
        Ingresar ingresar = new Ingresar();
        Modificar modificar = new Modificar();
        Eliminar eliminar = new Eliminar();

        //variable op para guardar la opcion que el usuario ingrese
        int op=0;
        //usando el metodo elegir de la clase menu, le pido que ingrese una opcion y me la retorna
        //mientras no sea 5 (salir) se ejecuta el switch
        while(op!=5){
            op=menu.elegir();
            //dependiendo la accion que el usuario ingrese se ejecuta un metodo de la clase correspondiente
            switch(op){
                case 1:{
                    leer.leerTabla();
                    break;
                }
                case 2:{
                    ingresar.ingresarDatos();
                    break;
                }
                case 3:{
                    modificar.mod();
                    break;
                }
                case 4:{
                    eliminar.elim();
                    break;
                }
                case 5:{
                    System.out.println("Saliendo del programa...");
                    break;
                }
                default:{
                    System.out.println("Opcion no valida");
                    break;
                }
            }
        }
    }
}