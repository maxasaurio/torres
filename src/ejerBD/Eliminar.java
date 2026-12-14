package ejerBD;

import java.sql.Connection;//me va a pedir importar los diferentes controladores de la base de datos
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class Eliminar {

    public void elim(){
        Scanner entrada = new Scanner(System.in);

        //sirve para ingresar consultas
        PreparedStatement ps;
        //se utiliza cuando mi consulta devuelve algo, osea hay un select me devuelve algo rs
        ResultSet rs;

        //variables para guardar el codigo, el resultado y la respuesta del usuario
        int cod, resultado;
        String respuesta;

        try{
            // Abrimos la conexión usando la clase Conexion
            Conexion con = new Conexion();
            Connection conexion = con.getConnection();

            System.out.print("Ingrese el codigo del alumno a eliminar: ");
            cod = entrada.nextInt();
            // Buscamos el alumno para comprobar que exista
            ps = conexion.prepareStatement("select * from alumnos where id=?");
            ps.setInt(1, cod);
            rs = ps.executeQuery();

            if(rs.next()){
                //muestro los datos del alumno antes de eliminarlo
                System.out.println("codigo: "+rs.getInt("id")+
                        "\nNombre: "+rs.getString("nombre")+
                        "\nApellido: "+rs.getString("apellido")+
                        "\nEdad: "+rs.getString("edad")+"\n");

                //pido confirmacion para no borrar por error
                System.out.print("¿Seguro que desea eliminar este registro? (s/n): ");
                respuesta = entrada.next();

                //equalsIgnoreCase me acepta la s en mayuscula o minuscula
                if(respuesta.equalsIgnoreCase("s")){
                    //el where es para eliminar solo ese alumno, sin el se borra toda la tabla
                    ps = conexion.prepareStatement("delete from alumnos where id=?");
                    ps.setInt(1, cod);
                    //ejecuto el delete, me devuelve cuantos registros se eliminaron
                    resultado = ps.executeUpdate();

                    if(resultado > 0){
                        System.out.println("Registro eliminado correctamente");
                    }
                    else{
                        System.out.println("No se pudo eliminar el registro");
                    }
                }
                else{
                    System.out.println("Eliminacion cancelada");
                }
            }
            else{
                System.out.println("No existe el registro");
            }
            //cierro la conexion
            conexion.close();
        }
        //si hay algun error lo muestro en pantalla
        catch(Exception ex){
            System.out.println("Error: "+ex);
        }
    }
}