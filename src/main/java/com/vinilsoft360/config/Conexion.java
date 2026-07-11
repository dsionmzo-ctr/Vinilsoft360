package com.vinilsoft360.config;

import java.sql.Connection;
import java.sql.DriverManager;

public class Conexion {

    private static final String URL = "jdbc:mysql://localhost:3306/vinilsoft360";
    private static final String USER = "root";
    private static final String PASSWORD = "123456789"; 

    public static Connection conectar() {

        Connection conexion = null;

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            conexion = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Conexión exitosa.");

        } catch (Exception e) {

            System.out.println("Error al conectar.");
            e.printStackTrace();

        }

        return conexion;
    }

}