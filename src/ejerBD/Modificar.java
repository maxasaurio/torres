package ejerBD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class Modificar {

    public void mod(){
        Scanner entrada = new Scanner(System.in);

        PreparedStatement ps;
        ResultSet rs;

        int cod, edad, resultados;
        String nombre, apellido;

        try{
            Conexion con = new Conexion();
            Connection conexion = con.getConnection();

            System.out.print("ingrese el codigo del alumno a modificar: ");
            cod = entrada.nextInt();

            ps= conexion.prepareStatement("select * from alumnos where id=?");
            ps.setInt(1, cod);
            rs=ps.executeQuery();
            
            if(rs.next()){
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

                ps=conexion.prepareStatement("update alumnos set nombre=?, apellido=?, edad=? where id=?");
                ps.setString(1, nombre);
                ps.setString(2, apellido);
                ps.setInt(3, edad);
                ps.setInt(4, cod);
                resultados=ps.executeUpdate();
            }
            else{
                System.out.println("No existe el registro");
            }
            conexion.close();
        }
        catch(Exception ex){
            System.out.println("Error: "+ex);
        }
    }
}