package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculadoraDescuentosTest {

    @Test
    void testDescuentoNormal() {
        CalculadoraDescuentos calc = new CalculadoraDescuentos();
        assertEquals(80, calc.calcularPrecioFinal(100, 20));
    }

    @Test
    void testDescuentoCero() {
        CalculadoraDescuentos calc = new CalculadoraDescuentos();
        assertEquals(100, calc.calcularPrecioFinal(100, 0));
    }

    @Test
    void testDescuento100() {
        CalculadoraDescuentos calc = new CalculadoraDescuentos();
        assertEquals(0, calc.calcularPrecioFinal(100, 100));
    }

    @Test
    void testPrecioInvalido() {
        CalculadoraDescuentos calc = new CalculadoraDescuentos();
        assertThrows(IllegalArgumentException.class,
                () -> calc.calcularPrecioFinal(0, 10));
    }

    @Test
    void testDescuentoInvalido() {
        CalculadoraDescuentos calc = new CalculadoraDescuentos();
        assertThrows(IllegalArgumentException.class,
                () -> calc.calcularPrecioFinal(100, 150));
    }
}