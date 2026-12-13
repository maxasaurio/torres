package ejerBD;

import java.sql.Connection;//me va a pedir importar los diferentes cintroladores de la base de datos
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class Modificar {

    public void mod(){
        Scanner entrada = new Scanner(System.in);

        //sirve para ingresar consultas
        PreparedStatement ps;
        //se utilzaa cuando mi consulta devuelve algo, osea hay un select me devuelve algo rs
        ResultSet rs;

        //variables para guardar los datos del alumno
        int cod, edad, resultados;
        String nombre, apellido;

        try{
            // Abrimos la conexión usando la clase Conexion            
            Conexion con = new Conexion();
            Connection conexion = con.getConnection();

            System.out.print("ingrese el codigo del alumno a modificar: ");
            cod = entrada.nextInt();
            // Buscamos el alumno para comprobar que exista 
            ps= conexion.prepareStatement("select * from alumnos where id=?");
            ps.setInt(1, cod);
            rs=ps.executeQuery();
            
            if(rs.next()){
                //pido que ingrese los nuevos datos del alumno y los guardo en las variables
                System.out.println("codigo: "+rs.getInt("id")+
                        "\nNombre: "+rs.getString("nombre")+
                        "\nApellido: "+rs.getString("apellido")+
                        "\nEdad: "+rs.getString("edad")+"\n");

                entrada.nextLine();
                System.out.println("Ingrese el nuevo nombre: ");
                nombre=entrada.nextLine();
                System.out.println("Ingrese el nuevo apellido: ");
                apellido=entrada.nextLine();
                System.out.println("Ingrese la nueva edad: ");
                edad=entrada.nextInt();

                //para no andar concatenando pongo = ?
                ps=conexion.prepareStatement("update alumnos set nombre=?, apellido=?, edad=? where id=?");
                //nombre y apellido son string y edad es int
                ps.setString(1, nombre);
                ps.setString(2, apellido);
                ps.setInt(3, edad);
                ps.setInt(4, cod);
                //cierro la consulta y ejecuto la actualizacion de los datos
                resultados=ps.executeUpdate();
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