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
    ArrayList<Equipos> stds = new ArrayList();
    public void agregar(Equipos nuevo_equipo){
        stds.add(nuevo_equipo);
    }
    public void listar(){
        for(int i=0; i<stds.size();i++){
            stds.get(i).verDatos();
        }
    }
}
