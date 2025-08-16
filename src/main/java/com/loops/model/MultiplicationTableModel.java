package com.loops.model;

public class MultiplicationTableModel {

    /**
     * Genera una tabla de multiplicar para un número dado.
     *
     * @param n El número para el cual se generará la tabla de multiplicar.
     * @return Una cadena que representa la tabla de multiplicar del número n.
     */
    public String generateTable(int n) {
        // Usamos StringBuilder para construir el texto eficientemente
        StringBuilder table = new StringBuilder();
        for (int i = 1; i <= 10; i++) {
            int result = n * i;
            table.append(n).append(" x ").append(i).append(" = ").append(result);
            // Agrega salto de línea (excepto en la última línea)
            if (i < 10) {
                table.append("\n");
            }
        }
        // Devuelve el String completo
        return table.toString();
    }
}

