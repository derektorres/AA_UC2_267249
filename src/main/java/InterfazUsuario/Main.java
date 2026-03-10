/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package InterfazUsuario;

import static MetodosOrdenamiento.Ordenamientos.ordenamientoBurbuja;
import static MetodosOrdenamiento.Ordenamientos.ordenamientoSeleccion;

/**
 *
 * @author torre
 */
public class Main {
    
     public static void main(String[] args) {
         
        int[] datos = {10,82,1,23,0,3,42,66,11};
        ordenamientoBurbuja(datos);
        System.out.println("Arreglo ordenado por burbuja:");
        for (int i : datos) System.out.print(i + " ");
        
        
        int[] datos2 = {8,9,1,31,45,123,0,24,10};
        ordenamientoSeleccion(datos2);
        System.out.println("\nArreglo ordenado por seleccion:");
        for (int i : datos2) System.out.print(i + " ");
         
     }
    
    
        
    
}
