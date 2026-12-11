package ejerBD;
import com.mysql.jdbc.Connection;
import java.sql.ResultSet;
import java.sql.PreparedStatement;

public class Leer {
    PreparedStatement ps;
    ResultSet rs;

    public void leerTabla(){
        try{
            Conexion con = new Conexion();
            Connection conexion = con.getConnection();
            ps = conexion.prepareStatement("SELECT * from alumnos");
            rs = ps.executeQuery();
            int band=0;

            while(rs.next()){
                band = 1;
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

           conexion.close();
        }catch(Exception ex){
            System.out.println("Error: "+ex);
        }
    }

}