/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package MetodosOrdenamiento;

/**
 *
 * @author torre
 */
public class Ordenamientos {
    
    
    public static void ordenamientoBurbuja(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }
    //O(n**2)
    public static void ordenamientoSeleccion(int[] arr){
        int n = arr.length;
        for (int i = 0; i < n - 1 ; i++){
            int indiceMinimo = i;
            for (int j = i + 1; j < n; j++){
                if(arr[j] < arr[indiceMinimo]){
                    indiceMinimo = j;
                }
            }
            
            int aux = arr[indiceMinimo];
            arr[indiceMinimo] = arr[i];
            arr[i] = aux;
           
        }
    }
    //O(n**2)
    
    
    
    
    
    
    
    
    
    
    
    }
        