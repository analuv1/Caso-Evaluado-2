/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package casoevaluado2;

import javax.swing.JOptionPane;

/**
 *
 * @author Dell 7490
 */
public class Cuartos {

    //atributos
    private int numero;
    private double precio;
    private String tipo;
    private String estado;

    public Cuartos() { //constructor vacío 
    }

    public Cuartos(int numero, double precio, String tipo, String estado) { //constructor con los atributos
        this.numero = numero;
        this.precio = precio;
        this.tipo = tipo;
        this.estado = estado;
    }

    // getters and setters
    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    @Override
    public String toString() { //to string de la información
        return "Cuartos{" + "numero=" + numero + ", precio=" + precio + ", tipo=" + tipo + ", estado=" + estado + '}';
    }

}
