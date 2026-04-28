/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package empresaprestamos;

import java.util.ArrayList;

/**
 *
 * @author Usuario
 */
public class ControladorEquipos {
    ArrayList<Equipos> eqps = new ArrayList();
    public void agregar(Equipos nuevo_equipo){
        eqps.add(nuevo_equipo);
    }
    public void listar(){
        for(int i=0; i<eqps.size();i++){
            eqps.get(i).verDatos();
        }
    }
    public Equipos buscarPorNombre(String nombre) {
    for (Equipos e : eqps) {
        if (e.getNombre().equalsIgnoreCase(nombre)) {
            return e;
        }
    }
    return null; // Si no lo encuentra
}
}
