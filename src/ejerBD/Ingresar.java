package ejerBD;

import java.sql.Connection;//me va a pedir importar los diferentes cintroladores de la base de datos
import java.sql.PreparedStatement;
import java.util.Scanner;

public class Ingresar {

    /**
     * Solicita nombre, apellido y edad por consola e inserta un nuevo alumno en la tabla alumnos.
     */
    public void ingresarDatos() {
        Scanner entrada = new Scanner(System.in);

        try {
            Conexion con = new Conexion();
            Connection conexion = con.getConnection();

            System.out.print("Ingrese el nombre: ");
            String nombre = entrada.nextLine();

            System.out.print("Ingrese el apellido: ");
            String apellido = entrada.nextLine();

            System.out.print("Ingrese la edad: ");
            int edad = entrada.nextInt();

            PreparedStatement ps = conexion.prepareStatement(
                "INSERT INTO alumnos (nombre, apellido, edad) VALUES (?, ?, ?)"
            );
            ps.setString(1, nombre);
            ps.setString(2, apellido);
            ps.setInt(3, edad);

            int resultado = ps.executeUpdate();
            if (resultado > 0) {
                System.out.println("Registro guardado correctamente");
            } else {
                System.out.println("No se pudo guardar el registro");
            }

            ps.close();
            conexion.close();
        } catch (Exception ex) {
            System.out.println("Error: " + ex);
        }
    }
}
