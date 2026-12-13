package ejerBD;
import java.sql.Connection; //me va a pedir importar los diferentes cintroladores de la base de datos
import java.sql.DriverManager;



public class Conexion {
    //1ro obtenemos la url de la base de datos, el localhosto es el servidor, el puerto 3306 y escuela es el nombre de la base de datos
    public static final String URL="jdbc:mysql://localhost:3306/escuela?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    //usuario root y contraseña vacia, por que yo no configuro nada en la bsdt
    public static final String usuario="root";
    public static final String contraseña="";

    //creo el metodo getConnection
    public Connection getConnection(){
        //declaro un objeto del tipo conexion llamado Connection, que me trae la conexion
        //y es de tipo null por que si pasa algun error me lo retorna nulo/vacio, que esta conectado a la bsdt
        Connection conexion = null;

        //try cejecuta termina y retorna la conexion, si no puede se va al catch y me muestra el error
        try{
            //indicamos al dirve manager que usamos el jdbc para conectarme
            Class.forName("com.mysql.cj.jdbc.Driver");
            //en el obejto conexion le asigno el drive manager el getConnection con la url, usuario y contraseña
            //devolviendo un string, nota personal si falla se que fue el  (Connection)
            conexion=(Connection) DriverManager.getConnection(URL,usuario,contraseña);

        //si hubo algun error lo guarda en ex y me lo muestra en pantalla
        }catch(Exception ex){
            System.out.println("Error: "+ex);
        }
        return conexion;
    }
}
