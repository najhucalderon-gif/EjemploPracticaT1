/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package empresaprestamos;

import java.util.Scanner;

/**
 *
 * @author Usuario
 */
public class EmpresaPrestamos {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here

         Scanner sc = new Scanner(System.in);
        String rpta="s";
        ControladorEquipos eq = new ControladorEquipos();
        ControladorUsuarios us = new ControladorUsuarios();
        while(rpta.equals("s"))
        {
            Equipos equi = new Equipos();
            System.out.println("Ingrese el nombre del equipo");
            String n=sc.nextLine();
            equi.setNombre(n);
            System.out.println("Ingrese la marca");
            String m=sc.nextLine();
            equi.setMarca(m);
            System.out.println("Ingrese el modelo");
            String mo=sc.nextLine();
            equi.setModelo(mo);
            System.out.println("Ingrese cantidad");
            int c=sc.nextInt();
            equi.setCantidad(c);
            String d;
            if (c > 0){
                d = "disponible";
            }
            else{
                d =  "no disponible";
            }
                
            equi.setDisponible(d);
            equi.verDatos();
            eq.agregar(equi);
            sc.nextLine();
            System.out.println("Desea agregar otro equipo: s/n");
            rpta=sc.nextLine();
        }   
        System.out.println("Listando los esquipos");
        eq.listar();
        rpta="s";
        while(rpta.equals("s"))
        {
            Usuario usua = new Usuario();
            System.out.println("Ingrese el nombre del usuario");
            String n=sc.nextLine();
            usua.setNombre(n);
            System.out.println("Ingrese el documento");
            String d=sc.nextLine();
            usua.setDocumento(d);
            System.out.println("Ingrese el telefono");
            String t=sc.nextLine();
            usua.setTelefono(t);
            usua.verDatos();
            us.agregar(usua);
            System.out.println("Desea agregar otro usuario: s/n");
            rpta=sc.nextLine();
        }   
        System.out.println("Listando los usuarios");
        us.listar();
        
        // --- Lógica para realizar un préstamo ---
        System.out.println("\n--- REGISTRO DE NUEVO PRÉSTAMO ---");
        System.out.println("Ingrese el nombre del equipo a prestar:");
        String nombreEq = sc.nextLine();
        Equipos equipoEncontrado = eq.buscarPorNombre(nombreEq);

        System.out.println("Ingrese el documento del usuario:");
        String docUs = sc.nextLine();
        Usuario usuarioEncontrado = us.buscarPorDocumento(docUs);

        if (equipoEncontrado != null && usuarioEncontrado != null) {
            // Creamos la instancia de Prestamo
            Prestamo p = new Prestamo();
    
            // Asociamos los objetos encontrados
            p.setEquipo(equipoEncontrado);
            p.setUsuario(usuarioEncontrado);
    
            // Ejecutamos la lógica que programamos antes
            p.registrarPrestamo();
    
            // Mostramos cómo quedó el equipo
            equipoEncontrado.verDatos();
            } else {
            System.out.println("Error: Equipo o Usuario no encontrados.");
        }
        
    }
    
}
