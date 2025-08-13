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
public abstract class UsuarioBase {
        protected int idUsuario;
        protected String nombre;
        protected int puntuacion;
        protected String imagenPerfil;
        protected Estadisticas estadisticas;
        protected Map<String,String> diccionario;
    public UsuarioBase() {
        this.nombre="usuario "+(Math.random()*10);
        this.puntuacion=0;
        this.imagenPerfil="default";
        this.estadisticas=new Estadisticas(idUsuario);       
        this.diccionario=new HashMap<>();
    }
    
    protected void actualizarDiccionario(String palabra,String significado){
        this.diccionario.put(palabra, significado);
    }
    protected String getNombre() {
        
        return nombre;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    protected void setNombre(String nombre) {
        this.nombre = nombre;
    }

    protected int getPuntuacion() {
        return puntuacion;
    }

    protected void setPuntuacion(int puntuacion) {
        this.puntuacion = puntuacion;
    }

    protected String getImagenPerfil() {
        return imagenPerfil;
    }

    protected void setImagenPerfil(String imagenPerfil) {
        this.imagenPerfil = imagenPerfil;
    }

    protected Estadisticas getEstadisticas() {
        return estadisticas;
    }

    protected void setEstadisticas(Estadisticas estadisticas) {
        this.estadisticas = estadisticas;
    }
    
    
}
