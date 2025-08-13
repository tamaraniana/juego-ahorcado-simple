/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelos;

import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author tami-star
 */
public class UsuarioExistente extends UsuarioBase{
    
    public UsuarioExistente(String nombre){
        this.nombre=nombre;
        this.estadisticas=cargarEstadisticas();
        this.imagenPerfil=cargarDatosPrincipales("imagenPerfil");
        this.puntuacion=Integer.parseInt(cargarDatosPrincipales("puntuacion"));
        this.diccionario=cargarDiccionario();
    }
    
    private Estadisticas cargarEstadisticas(){
        /*boceto para cargar
            1º_leer archivo de texto o base de datos local que tenga los datos de estadisticas
            2º_usar esos datos para crear una estadistica
            3º_retornar esa estadistica
        */
        return new Estadisticas(idUsuario);
    }
    private Map<String,String> cargarDiccionario(){
        /*boceto para cargar
            1º_leer archivo de texto o base de datos local que tenga las palabras descubiertas por el usuario y sus significados
            2º_usar esos datos para crear un mapa con clave y llave , palabra-significado
            3º_retornar ese mapa
        */
        return new HashMap<>();
    }
    private String cargarDatosPrincipales(String atributo){
        return switch (atributo) {
            case "puntuacion" -> "0";
            case "imagenPerfil" -> "imagen"/*buscar imagen de perfil*/;
            default -> "atributo desconocido" /*buscar puntuacion en bd y retornar*/;
        };
    }
}
