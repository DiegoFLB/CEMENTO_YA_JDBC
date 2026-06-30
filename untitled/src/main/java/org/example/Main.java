package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/cemento_ya";
        String user = "root";
        String password = "diegofer.2411";

        try {
            Connection conn = DriverManager.getConnection(url, user, password);


            String insertQuery = "insert into personas (nombres, apellidos, cedula, fecha_nacimiento) values('diego fernando','lozano barrios','1110585145','1994-09-24')";
            int rowsAffected = conn.createStatement().executeUpdate(insertQuery);
            if (rowsAffected > 0) {
                System.out.println(rowsAffected + " rows affected");
                ResultSet rs = conn.createStatement().executeQuery("select * from personas");


                while (rs.next()) {
                    System.out.println(rs.getString("nombres"));
                    System.out.println(rs.getString("apellidos"));
                    System.out.println(rs.getString("cedula"));
                    System.out.println(rs.getString("fecha_nacimiento"));
                    System.out.println(" ");


                }

            }
/*


            String updateQuery = " Update personas SET id = 80, nombres ='pepito', apellidos = 'perez', cedula ='1110551641', fecha_nacimiento = '1994-01-20';
            int rowsUpdated = conn.createStatement().executeUpdate(updateQuery);
            if (rowsUpdated > 0) {
                System.out.println(rowsUpdated + " rows updated");
                ResultSet rs = conn.createStatement().executeQuery("select * from personas");


                while (rs.next()) {
                    System.out.println(rs.getString("id"));
                    System.out.println(rs.getString("nombres"));
                    System.out.println(rs.getString("apellidos"));
                    System.out.println(rs.getString("cedula"));
                    System.out.println(rs.getString("fecha_nacimiento"));
                    System.out.println(" ");
                }
            }


            String deleteQuery = "DELETE FROM personas WHERE id = 100";
            int rowsDeleted = conn.createStatement().executeUpdate(deleteQuery);

            System.out.println(rowsDeleted + " rows deleted");

            ResultSet rs = conn.createStatement().executeQuery("SELECT * FROM personas");

            while (rs.next()) {
                System.out.println(rs.getString("id"));
                System.out.println(rs.getString("nombres"));
                System.out.println(rs.getString("apellidos"));
                System.out.println(rs.getString("cedula"));
                System.out.println(rs.getString("fecha_nacimiento"));
                System.out.println(" ");
            }




        }

*/
        }
        catch (Exception e) {
            System.out.println(e.getMessage());
        }








    }
}
