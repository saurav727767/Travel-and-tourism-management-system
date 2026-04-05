package travel.management.system;

import java.sql.*;

public class Conn {

    Connection c;
    Statement s;

    public Conn() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            c = DriverManager.getConnection(
                "jdbc:mysql://127.0.0.1:3306/travelmanagementsystem?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC",
                "root",
                "72Sa77ur67av"
            );

            s = c.createStatement();

            System.out.println("Database Connected Successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

