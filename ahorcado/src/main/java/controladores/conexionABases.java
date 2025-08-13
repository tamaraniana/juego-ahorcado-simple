/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controladores;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author tami-star
 */
public class conexionABases {
    private static Connection conexion=null;
    public static Connection conectar(){
        try{
            if(conexion==null){
                Class.forName("org.sqlite.JDBC");
                String url="jdbc:sqlite:/home/tami-star/Desktop/juego-ahorcado-simple/ahorcadodb.db";
                conexion=DriverManager.getConnection(url);
                System.out.println("conexion exitosa");
                return conexion;
                
            }else{
                System.out.println("ya esta conectado");
                return conexion;
            }
        }catch (ClassNotFoundException ex) {
            System.err.println("Error al cargar el controlador JDBC: " + ex.getMessage());
            return null;
        }catch(SQLException e){
            System.out.println("error al intentar crear conexion con base de datos: "+ e.getMessage());
            return null;
        }
    }
    
    public static void desconectar(){
        try{
            if(conexion!=null){
                conexion.close();
            }
        }catch(SQLException e){
            System.out.println("error al intentar cerrar conexion con base de datos: "+ e.getMessage());
        }
    }
}
