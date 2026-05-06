/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package MetodosBusqueda;

/**
 *
 * @author torre
 */
public class Nodo {
    
    int valor; // El dato que guarda el nodo
    Nodo izq;  // Referencia al hijo izquierdo
    Nodo der;  // Referencia al hijo derecho

   public Nodo(int valor) {
       this.valor = valor;
       this.izq = null;
       this.der = null;
   }
   
   
}
