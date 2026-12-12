package ejerBD;

public class Main{
    public static void main(String[]args){
        Menu menu = new Menu();
        Leer leer = new Leer();
        Ingresar ingresar = new Ingresar();
        Modificar modificar = new Modificar();

        int op=0;
        while(op!=5){
            op=menu.elegir();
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
                    break;
                }
                case 5:{
                    break;
                }   

                    
            }
            
        }
    }
}