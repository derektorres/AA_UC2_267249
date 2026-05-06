/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package MetodosBusqueda;

/**
 *
 * @author torre
 */
public class Bst {
    Nodo raiz;

    /**
     * Metodo publico para insertar un nuevo valor en el árbol.
     * Llama al método recursivo para encontrar la posición correcta.
     */
    public void insertar(int valor) {
        raiz = insertarRecursivo(raiz, valor);
    }

    /**
     * Metodo privado y recursivo que inserta el nodo manteniendo la propiedad del BST:
     * Menores a la izquierda, mayores a la derecha.
     */
    private Nodo insertarRecursivo(Nodo actual, int valor) {
        if (actual == null) {
            return new Nodo(valor);
        }

        if (valor < actual.valor) {
            actual.izq = insertarRecursivo(actual.izq, valor); //ir a la izquierda
        } else if (valor > actual.valor) {
            actual.der = insertarRecursivo(actual.der, valor); //ir a la derecha
        }

        return actual; //Devuelve la raíz del subarbol
    }

    /**
     * Metodo publico para buscar un valor en el arbol
     */
    public boolean buscar(int clave) {
        return buscarRecursivo(raiz, clave);
    }

    /**
     * Metodo privado y recursivo que busca un valor y
     * Devuelve true si lo encuentra y false si llega a un nodo nulo
     */
    private boolean buscarRecursivo(Nodo actual, int clave) {
        if (actual == null) return false; //No encontrado

        if (clave == actual.valor) return true; //Encontrado

        if (clave < actual.valor) {
            return buscarRecursivo(actual.izq, clave); //Buscar a la izquierda
        } else {
            return buscarRecursivo(actual.der, clave); //Buscar a la derecha
        }
    }

    /**
     * Metodo publico para eliminar un valor del arbol
     */
    public void eliminar(int valor) {
        raiz = eliminarRecursivo(raiz, valor);
    }

    /**
     * Metodo privado y recursivo que busca el nodo a eliminar y maneja los 3 casos de eliminacion:
     * 1-Nodo sin hijos 
     * 2-Nodo con un solo hijo
     * 3-Nodo con dos hijos 
     */
    private Nodo eliminarRecursivo(Nodo actual, int valor) {
        if (actual == null) return null;

        //Busca el nodo a eliminar
        if (valor < actual.valor) {
            actual.izq = eliminarRecursivo(actual.izq, valor);
        } else if (valor > actual.valor) {
            actual.der = eliminarRecursivo(actual.der, valor);
        } else {
           

            //Caso 1 y 2 Sin hijos o con un solo hijo
            if (actual.izq == null) return actual.der;
            if (actual.der == null) return actual.izq;

            //Caso 3 Dos hijos
            //Encontramos el sucesor inorden (el valor minimo del subarbol derecho)
            actual.valor = encontrarMinimo(actual.der); 
            //Eliminamos el nodo sucesor que acabamos de copiar
            actual.der = eliminarRecursivo(actual.der, actual.valor); 
        }

        return actual;
    }

    /**
     *Funcion auxiliar para encontrar el valor minimo de un subarbol
     *Se usa para encontrar el sucesor inorden al eliminar un nodo con dos hijos
     */
    private int encontrarMinimo(Nodo actual) {
        int min = actual.valor;
        while (actual.izq != null) {
            min = actual.izq.valor;
            actual = actual.izq;
        }
        return min;
    }

    /**
     * Metodo publico para imprimir el árbol en recorrido inorden
     *Este recorrido visita Izquierda -> Raíz -> Derecha (imprime de forma ascendente)
     */
    public void recorridoInorden() {
        inordenRecursivo(raiz);
        System.out.println(); 
    }

    /**
     *Metodo privado y recursivo para el recorrido inorden
     */
    private void inordenRecursivo(Nodo actual) {
        if (actual != null) {
            inordenRecursivo(actual.izq);
            System.out.print(actual.valor + " ");
            inordenRecursivo(actual.der);
        }
    }

    public static void main(String[] args) {

        Bst arbolBinario = new Bst();
        
        int[] valores = {50, 30, 70, 20, 40, 60, 80};
        System.out.println("valores insertados: 50, 30, 70, 20, 40, 60, 80");
        for (int v : valores) {
            arbolBinario.insertar(v);
        }

        
        System.out.print("Recorrido inorden antes de eliminar: ");
        arbolBinario.recorridoInorden();
        
        System.out.println("\n------------------------------------------------");

        
        System.out.println("eliminacion del nodo con valor 50");
        arbolBinario.eliminar(50);
        
        System.out.println("EXPLICACION DE LA ELIMINACION: "
                + "como el nodo 50 es la raiz y tiene dos hijos, aplicamos el metodo del 'sucesor inorden'\n"
                + "esto significa que buscamos el valor mas pequeño del subarbol derecho (en este caso 60)\n"
                + "copiamos ese valor al nodo donde estaba el 50 y luego eliminamos el nodo original del 60\n");
        System.out.println("------------------------------------------------\n");
        System.out.print("recorrido inorden despies de la eliminación: ");
        arbolBinario.recorridoInorden();
        System.out.println("\n------------------------------------------------");
        System.out.println("resultados de las busquedas:");
        int[] busquedas = {30, 50, 60};
        for (int b : busquedas) {
            boolean encontrado = arbolBinario.buscar(b);
            if (encontrado) {
                System.out.println("el valor " + b + " Si fue encontrado en el arbol.");
            } else {
                System.out.println("el valor " + b + " No fue encontrado en el arbol.");
            }
        }
    }
}
