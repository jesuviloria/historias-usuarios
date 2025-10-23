package com.minitienda.app.utils;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;

public class ConnectionFactory {

    private static final String ARCHIVO_PROPIEDADES = "/db.properties";

    private static String url;
    private static String usuario;
    private static String password;
    private static String driver;

    static {
        try (InputStream is = ConnectionFactory.class.getResourceAsStream(ARCHIVO_PROPIEDADES)) {
            Properties props = new Properties();
            props.load(is);

            url = props.getProperty("db.url");
            usuario = props.getProperty("db.user");
            password = props.getProperty("db.password");
            driver = props.getProperty("db.driver");

            Class.forName(driver);
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Error al cargar configuración base de datos", e);
        }
    }

    public static Connection getConnection() throws Exception {
        return DriverManager.getConnection(url, usuario, password);
    }
}
