/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package empresaprestamos;

/**
 *
 * @author Usuario
 */
public class Equipos {

    private String nombre;
    private String marca;
    private String modelo;
    private int cantidad;
    private String disponible;
    

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public String getDisponible() {
        return disponible;
    }

    public void setDisponible(String disponible) {
        this.disponible = disponible;
    }

    

    
    public void verDatos(){
        System.out.println("EQUIPOS Nombre: "+this.nombre+" Modelo: "+this.modelo+
                " Marca: "+this.marca+" Disponibilidad: "
                +this.disponible);
    }
}
