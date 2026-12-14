
package ejerBD;

import java.sql.Connection;//me va a pedir importar los diferentes controladores de la base de datos
import java.sql.PreparedStatement;
import java.util.Scanner;

public class Ingresar {

    /**
     * Solicita nombre, apellido y edad por consola e inserta un nuevo alumno en la tabla alumnos.
     */
    public void ingresarDatos() {
        Scanner entrada = new Scanner(System.in);

        try {
            // Abrimos la conexión usando la clase Conexion
            Conexion con = new Conexion();
            Connection conexion = con.getConnection();

            //pido que ingrese los datos del alumno y los guardo en las variables
            System.out.print("Ingrese el nombre: ");
            String nombre = entrada.nextLine();

            System.out.print("Ingrese el apellido: ");
            String apellido = entrada.nextLine();

            System.out.print("Ingrese la edad: ");
            int edad = entrada.nextInt();

            //sirve para ingresar consultas, para no andar concatenando pongo ?
            PreparedStatement ps = conexion.prepareStatement(
                "INSERT INTO alumnos (nombre, apellido, edad) VALUES (?, ?, ?)"
            );
            //nombre y apellido son string y edad es int
            ps.setString(1, nombre);
            ps.setString(2, apellido);
            ps.setInt(3, edad);

            //ejecuto el insert, me devuelve cuantos registros se guardaron
            int resultado = ps.executeUpdate();
            if (resultado > 0) {
                System.out.println("Registro guardado correctamente");
            } else {
                System.out.println("No se pudo guardar el registro");
            }

            //cierro la consulta y la conexion
            ps.close();
            conexion.close();
        }
        //si hay algun error lo muestro en pantalla
        catch (Exception ex) {
            System.out.println("Error: " + ex);
        }
    }
}