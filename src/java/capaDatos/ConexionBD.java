package capaDatos;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {
    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";
    // Ajustes recomendados: UTF-8, zona horaria, sin SSL, allowPublicKeyRetrieval p/ entornos locales
    private static final String URL =
        "jdbc:mysql://localhost:3306/ventas_guerrero"
      + "?useUnicode=true&characterEncoding=UTF-8"
      + "&serverTimezone=America/Lima"
      + "&useSSL=false&allowPublicKeyRetrieval=true";

    private static final String USUARIO = "root";
    private static final String CLAVE    = "200209";

    public static Connection cnn;

    public ConexionBD() { this.cnn = null; }

    // Conectar
    public Connection Conectar() {
        try {
            Class.forName(DRIVER);
            cnn = DriverManager.getConnection(URL, USUARIO, CLAVE);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        return cnn;
    }

    // Desconectar
    public void Desconectar() {
        try {
            if (cnn != null && !cnn.isClosed()) cnn.close();
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
