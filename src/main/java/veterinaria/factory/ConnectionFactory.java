package veterinaria.factory;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/**
 * Crea conexiones a MySQL Server (Windows) con MySQL Connector/J.
 * Los datos de conexion se leen de src/main/resources/db.properties.
 */
public final class ConnectionFactory {

    private static final String DRIVER_POR_DEFECTO = "com.mysql.cj.jdbc.Driver";
    private static final Properties PROPIEDADES = new Properties();

    static {
        try (InputStream entrada = ConnectionFactory.class.getResourceAsStream("/db.properties")) {
            if (entrada == null) {
                throw new IllegalStateException("No se encontro el archivo /db.properties");
            }
            PROPIEDADES.load(entrada);
        } catch (IOException e) {
            throw new IllegalStateException("No se pudo leer db.properties", e);
        }

        String driver = PROPIEDADES.getProperty("db.driver", DRIVER_POR_DEFECTO);
        try {
            Class.forName(driver);
        } catch (ClassNotFoundException e) {
            throw new IllegalStateException("No se encontro el driver " + driver
                    + ". Agrega la dependencia com.mysql:mysql-connector-j al pom.xml "
                    + "y recarga Maven.", e);
        }
    }

    private ConnectionFactory() {
    }

    public static Connection getConnection() throws SQLException {
        try {
            return DriverManager.getConnection(
                    PROPIEDADES.getProperty("db.url"),
                    PROPIEDADES.getProperty("db.user"),
                    PROPIEDADES.getProperty("db.password", ""));
        } catch (SQLException e) {
            throw new SQLException("No se pudo conectar a MySQL. Revisa que el servicio "
                    + "\"MySQL80\" este iniciado (Win + R > services.msc) y que el usuario "
                    + "y la contrasena de db.properties sean correctos.\nDetalle: "
                    + e.getMessage(), e.getSQLState(), e.getErrorCode(), e);
        }
    }
}
