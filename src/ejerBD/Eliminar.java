package ejerBD;

import java.sql.Connection;          // Representa la conexión con la base de datos
import java.sql.PreparedStatement;   // Permite preparar consultas SQL con parámetros (?)
import java.sql.ResultSet;           // Guarda los resultados de un SELECT
import java.util.Scanner;            // Permite leer lo que se escribe por consola

public class Eliminar {

    /**
     * Pide el código de un alumno, muestra sus datos y,
     * si el usuario confirma, lo elimina de la tabla alumnos.
     */
    public void elim(){
        Scanner entrada = new Scanner(System.in);

        PreparedStatement ps;
        ResultSet rs;

        int cod, resultado;   // cod: id del alumno / resultado: filas eliminadas
        String respuesta;     // respuesta de la confirmación (s/n)

        try{
            // Abrimos la conexión usando la clase Conexion
            Conexion con = new Conexion();
            Connection conexion = con.getConnection();

            System.out.print("Ingrese el codigo del alumno a eliminar: ");
            cod = entrada.nextInt();

            // Buscamos el alumno para comprobar que exista
            ps = conexion.prepareStatement("select * from alumnos where id=?");
            ps.setInt(1, cod);   // reemplaza el primer ? por el código ingresado
            rs = ps.executeQuery();

            // rs.next() devuelve true si se encontró el registro
            if(rs.next()){
                // Mostramos los datos antes de eliminar
                System.out.println("codigo: "+rs.getInt("id")+
                        "\nNombre: "+rs.getString("nombre")+
                        "\nApellido: "+rs.getString("apellido")+
                        "\nEdad: "+rs.getString("edad")+"\n");

                // Pedimos confirmación para no borrar por error
                System.out.print("¿Seguro que desea eliminar este registro? (s/n): ");
                respuesta = entrada.next();

                // equalsIgnoreCase acepta tanto "s" como "S"
                if(respuesta.equalsIgnoreCase("s")){
                    // El where es importante: sin él se borraría toda la tabla
                    ps = conexion.prepareStatement("delete from alumnos where id=?");
                    ps.setInt(1, cod);
                    resultado = ps.executeUpdate();   // devuelve cuántas filas se borraron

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

            // Cerramos la conexión
            conexion.close();
        }
        catch(Exception ex){
            // Captura errores de conexión, de SQL o de datos mal ingresados
            System.out.println("Error: "+ex);
        }
    }
}