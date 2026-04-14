/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package MetodosOrdenamiento;

import java.util.Arrays;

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
    
    public static void insertionSort(int[] arr){
        int n = arr.length;
        
        for (int i = 1; i < n; i++){
            int key = arr[i];
            int j = i - 1;
            
            while(j >= 0 && arr[j] > key){
                arr[j + 1] = arr[j];
                j = j-1;
                
            }
            arr[j + 1] = key;
        }
    }
    
    
    
    
    
    public static void quicksort(int[] arr, int inicio, int fin){
        if(inicio < fin){
            int pivoteIndice = particion(arr, inicio, fin);
            
            System.out.println("\nel indice del pivote es: " + pivoteIndice + " y el arreglo acutalmente es: " + Arrays.toString(arr));
            
            System.out.println("Izquierda");
            quicksort(arr, inicio, pivoteIndice - 1);
            System.out.println("Derecha");
            quicksort(arr, pivoteIndice + 1, fin);
        }
    }
    
    public static int particion(int[] arr, int inicio, int fin){
        int pivote = arr[fin];
        int i = inicio - 1;
        
        for(int j = inicio; j < fin; j++){
            if (arr[j] < pivote){
                i++;
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
         
        }
        
        int temp = arr[i + 1];
        arr[i + 1] = arr[fin];
        arr[fin] = temp;
        
        return i + 1;
        
    }
    
    
    public static void mergeSort(int[] arr, int left, int right) {
        //SI LA SUBLISTA TIENE 0 O 1 ELEMENTO (ÍNDICES IGUALES O INVÁLIDOS), NO HAY NADA QUE ORDENAR, ASÍ QUE RETORNA.
        if (left >= right) return;

        //DIVIDE LA PORCIÓN EN DOS MITADES
        int mid = (left + right) / 2;
        //LLAMA RECURSIVAMENTE PARA ORDENAR LA PRIMERA MITAD (DESDE LEFT HASTA MID
        mergeSort(arr, left, mid);
        //LLAMA RECURSIVAMENTE PARA ORDENAR LA SEGUNDA MITAD (DESDE MID+1 HASTA RIGHT)
        mergeSort(arr, mid + 1, right);
        //DESPUES DE ORDENAR AMBAS MITADES, LAS FUSIONA EN ORDEN LLAMANDO A MERGE
        merge(arr, left, mid, right);
    }

    public static void merge(int[] arr, int left, int mid, int right) {
        //CREA UN ARREGLO TEMPORAL TEMP CON EL TAMAÑO EXACTO DE LA PORCIÓN QUE SE VA A FUSIONAR DESDE LEFT HASTA RIGHT
        int[] temp = new int[right - left + 1];
        //INICIALIZA TRES INDICES: I RECORRE LA PRIMERA MITAD, J LA SEGUNDA MITAD, K LA POSICION ACTUAL DENTRO DE TEMP
        int i = left, j = mid + 1, k = 0;

        //BUCLE QUE COMPARA ELEMENTOS DE LAS DOS MITADES MIENTRAS AMBOS TENGAN ELEMENTOS SIN CONSUMIR 
        //SI ARR[I] ES MENOR O IGUAL QUE ARR[J] COPIA ARR[I] A TEMP[K] Y AVANZA I SINO COPIA ARR[J] Y AVANZA J K++ AVANZA EN TEMP
        while (i <= mid && j <= right)
            temp[k++] = (arr[i] <= arr[j]) ? arr[i++] : arr[j++];

        //SI QUEDARON ELEMENTOS EN LA PRIMERA MITAD, LOS COPIA TODOS A TEMP
        while (i <= mid) temp[k++] = arr[i++];
        //SI QUEDARON ELEMENTOS EN LA SEGUNDA MITAD, LOS COPIA TODOS A TEMP
        while (j <= right) temp[k++] = arr[j++];

        //COPIA TODO EL CONTENIDO DE TEMP DE VUELTA A ARR, COMENZANDO EN LA POSICIÓN LEFT.
        //SYSTEM.ARRAYCOPY ES EFICIENTE PARA COPIAR BLOQUES DE MEMORIA
        System.arraycopy(temp, 0, arr, left, temp.length);
    }
    
    
    
    
    
    
    
    }
        