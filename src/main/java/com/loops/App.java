package com.loops;

import com.loops.model.MultiplicationTableModel;

/**
 * Clase principal de la aplicación.
 * Aquí se inicializa el modelo y se genera una tabla de multiplicar.
 */
public final class App {
    private App() {
    }

    public static void main(String[] args) {
        MultiplicationTableModel model = new MultiplicationTableModel();  // Inicializamos
        String result = model.generateTable(5);  // Usamos el objeto creado
        System.out.println(result);
    }
}
