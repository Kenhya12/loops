package com.loops.model;

import org.junit.jupiter.api.Test;  // Importa JUnit para tests
import static org.junit.jupiter.api.Assertions.assertEquals;  // Para verificar resultados

public class MultiplicationTableModelTest {

    @Test  // Test para n=5
    public void testGenerateTableFor5() {
        MultiplicationTableModel table = new MultiplicationTableModel();
        // Resultado esperado para n=5
        String expected = "5 x 1 = 5\n" +
                        "5 x 2 = 10\n" +
                        "5 x 3 = 15\n" +
                        "5 x 4 = 20\n" +
                        "5 x 5 = 25\n" +
                        "5 x 6 = 30\n" +
                        "5 x 7 = 35\n" +
                        "5 x 8 = 40\n" +
                        "5 x 9 = 45\n" +
                        "5 x 10 = 50";
        assertEquals(expected, table.generateTable(5));
    }


    @Test // Test para n=0
    public void testGenerateTableFor0() {
        MultiplicationTableModel table = new MultiplicationTableModel();
        // Resultado esperado para n=0
        String expected = "0 x 1 = 0\n" +
                        "0 x 2 = 0\n" +
                        "0 x 3 = 0\n" +
                        "0 x 4 = 0\n" +
                        "0 x 5 = 0\n" +
                        "0 x 6 = 0\n" +
                        "0 x 7 = 0\n" +
                        "0 x 8 = 0\n" +
                        "0 x 9 = 0\n" +
                        "0 x 10 = 0";
        assertEquals(expected, table.generateTable(0));
    }
}
