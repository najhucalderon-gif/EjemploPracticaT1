/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package empresaprestamos;

/**
 *
 * @author Usuario
 */
public class Prestamo {
    private String fechaEntrega;
    private String fechaDevolucion;
    private Equipos equipo;
    private Usuario usuario;

    public String getFechaEntrega() {
        return fechaEntrega;
    }

    public void setFechaEntrega(String fechaEntrega) {
        this.fechaEntrega = fechaEntrega;
    }

    public String getFechaDevolucion() {
        return fechaDevolucion;
    }

    public void setFechaDevolucion(String fechaDevolucion) {
        this.fechaDevolucion = fechaDevolucion;
    }

    public Equipos getEquipo() {
        return equipo;
    }

    public void setEquipo(Equipos equipo) {
        this.equipo = equipo;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }
    
    
    public void registrarPrestamo(){
        if (equipo != null && equipo.getCantidad() > 0) {
        int nuevaCantidad = equipo.getCantidad() - 1;
        equipo.setCantidad(nuevaCantidad);
        if (nuevaCantidad == 0) {
            equipo.setDisponible("no disponible");
        }
        
        // Asignar fecha de hoy automáticamente
        this.fechaEntrega = java.time.LocalDate.now().toString();
        
        System.out.println("EXITO: Prestamo de " + equipo.getNombre() + " a " + usuario.getNombre());
    } else {
        System.out.println("ERROR: El equipo no tiene stock o no existe.");
    }
    }
    public void registrarDevolucion(){
        if (equipo != null) {
        int nuevaCantidad = equipo.getCantidad() + 1;
        equipo.setCantidad(nuevaCantidad);
        
        equipo.setDisponible("disponible");
        
        this.fechaDevolucion = java.time.LocalDate.now().toString();
        
        System.out.println("EXITO: Devolución registrada para " + equipo.getNombre());
    } else {
        System.out.println("ERROR: No hay equipo vinculado a este préstamo.");
    }
    } 
}
