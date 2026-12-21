package com.oracle.desktop.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionOracle {

    // ajusta estos valores a tu instalacion de ORACLE 19c!
    private static final String DB_URL ="jdbc:oracle:thin:@//localhost:1521/orcl";
    private static final String DB_USER = "system";
    private static final String DB_PASSWORD = "Tapiero123";

    private ConexionOracle()
    {
        // evita instanciar esta clase de utilidades!
    }

    public static Connection obtenerConexion() throws SQLException
    {
        return DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
    }   
}
