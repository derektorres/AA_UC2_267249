/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package InterfazUsuario;

import static MetodosOrdenamiento.Ordenamientos.insertionSort;
import static MetodosOrdenamiento.Ordenamientos.ordenamientoBurbuja;
import static MetodosOrdenamiento.Ordenamientos.ordenamientoSeleccion;
import static MetodosOrdenamiento.Ordenamientos.quicksort;
import static MetodosOrdenamiento.Ordenamientos.mergeSort;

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
        
        int[] datos3 = {10,4,24,3,8,12};
        insertionSort(datos3);
        System.out.println("\nArreglo ordenado por Inserccion:");
        for (int i : datos3) System.out.print(i + " ");
        
        int[] datos4 = {2,1,2,0,8,-3};
        quicksort(datos4, 0, datos4.length - 1);
        System.out.println("\nArreglo ordenado por quicksort:");
        for (int i : datos4) System.out.print(i + " ");
        
        int[] datos5 = {38, 27, 43, 3, 9, 82, 10};
        mergeSort(datos5, 0, datos5.length - 1);
        System.out.println("\nArreglo ordenado por merge sort:");
        for (int i : datos5) System.out.print(i + " ");
        
        
         
     }
    
    
        
    
}
