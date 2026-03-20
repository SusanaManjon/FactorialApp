/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.example;

/**
 *
 * @author manjo
 */
public class CalculadoraDescuentos {

    public double calcularPrecioFinal(double precioOriginal, double porcentajeDescuento) {

        if (precioOriginal <= 0) {
            throw new IllegalArgumentException("El precio original debe ser mayor que cero");
        }

        if (porcentajeDescuento < 0 || porcentajeDescuento > 100) {
            throw new IllegalArgumentException("El porcentaje debe estar entre 0 y 100");
        }

        if (porcentajeDescuento == 100) {
            return 0;
        }

        if (porcentajeDescuento == 0) {
            return precioOriginal;
        }

        double precioFinal = precioOriginal - (precioOriginal * porcentajeDescuento / 100);

        return Math.round(precioFinal * 100.0) / 100.0;
    }
}
