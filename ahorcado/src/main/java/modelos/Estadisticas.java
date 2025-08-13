/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelos;

/**
 *
 * @author tami-star
 */
public class Estadisticas {
       private UsuarioBase Usuario;
       private int partidasGanadas;
       private int partidasJugadas;
       private String palabrasDescubiertas;
       private String rango;
           
    public Estadisticas(int idUsuario){
        this.Usuario=new UsuarioNuevo();
        this.partidasGanadas=0;
        this.partidasJugadas=0;
        this.palabrasDescubiertas="0/999";
        this.rango="Aprendiz";
    }

    public Estadisticas(int partidasGanadas, int partidasJugadas, String palabrasDescubiertas, String rango) {
        this.partidasGanadas = partidasGanadas;
        this.partidasJugadas = partidasJugadas;
        this.palabrasDescubiertas = palabrasDescubiertas;
        this.rango=rango;
    }

    public int getPartidasGanadas() {
        return partidasGanadas;
    }

    public void setPartidasGanadas(int partidasGanadas) {
        this.partidasGanadas = partidasGanadas;
    }

    public int getPartidasJugadas() {
        return partidasJugadas;
    }

    public void setPartidasJugadas(int partidasJugadas) {
        this.partidasJugadas = partidasJugadas;
    }
    
    public String getPalabrasDescubiertas() {
        return palabrasDescubiertas;
    }

    public void setPalabrasDescubiertas(String palabrasDescubiertas) {
        this.palabrasDescubiertas = palabrasDescubiertas;
    }

    public String getRango() {
        return rango;
    }

    public void setRango(String rango) {
        this.rango = rango;
    }
    
    @Override
    public String toString(){
        return "Partidas Jugadas: "+this.partidasJugadas+"/n Partidas Ganadas: "+this.getPartidasGanadas()+"/n Palabras Descubiertas: "+this.palabrasDescubiertas+"/n Rango Actual: "+this.rango;
    }
}
