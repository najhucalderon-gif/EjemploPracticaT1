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
            System.out.println("Desea agregar otro estudiante: s/n");
            rpta=sc.nextLine();
        }   
        System.out.println("Listando los esquipos");
        eq.listar();
                
    }
    
}
