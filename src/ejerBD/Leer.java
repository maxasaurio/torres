package ejerBD;
import java.sql.Connection;//me va a pedir importar los diferentes cintroladores de la base de datos
import java.sql.ResultSet;
import java.sql.PreparedStatement;

public class Leer {

    //sirve para ingresar consultas
    PreparedStatement ps;
    //se utilzaa cuando mi consulta devuelve algo, osea hay un select me devuelve algo rs
    //si elimino o modifico no me devuelve nada
    ResultSet rs;

    public void leerTabla(){
        try{
            //creo un objeto de la clase conexion llamado con
            Conexion con = new Conexion();
            //le asigno a con el metodo getConnection, que me devuelve la conexion a la base de datos
            Connection conexion = con.getConnection();
            //le asigno conexion y preparar sentencia, que me permite preparar consultas sql con parametros
            ps = conexion.prepareStatement("SELECT * from alumnos");
            //le asigno ps.executeQuery() y lo que guarda ese string lo asigno a rs
            rs = ps.executeQuery();
            //ve los registros de la tabla alumnos y me los muestra en pantalla
            int band=0;

            //mientras siga recorriendo mi string rs, que me devuelve los datos de 
            //la tabla alumnos, me va a mostrar los datos  
            while(rs.next()){
                band = 1;
                //rs.getINt y getString me devuelve los campos de la tabla alumnos
                System.out.println("codigo: "+rs.getInt("id")+
                        "\nNombre: "+rs.getString("nombre")+
                        "\nApellido: "+rs.getString("apellido")+
                        "\nEdad: "+rs.getString("edad")+"\n");
            }        
            if (band==0){
                System.out.println("No existen registros");
            }
            /*
            if(rs.next()==false){
                System.out.println("No existen registros");
            }*/
           //cierro la conexion
           conexion.close();
        }catch(Exception ex){
            System.out.println("Error: "+ex);
        }
    }

}