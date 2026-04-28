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
public class ControladorUsuarios {
    ArrayList<Usuario> usrs = new ArrayList();
    public void agregar(Usuario nuevo_usuario){
        usrs.add(nuevo_usuario);
    }
    public void listar(){
        for(int i=0; i<usrs.size();i++){
            usrs.get(i).verDatos();
        }
    }
    public Usuario buscarPorDocumento(String documento) {
    for (Usuario u : usrs) {
        if (u.getDocumento().equals(documento)) {
            return u;
        }
    }
    return null;
}
}
