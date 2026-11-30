package com.cursojava;

import org.junit.jupiter.api.Test;
// Importa el método de comprobación assertEquals
import static org.junit.jupiter.api.Assertions.assertEquals;

// Clase de prueba para verificar el conversor (archivo
// ConversorTemperaturaTest.java)
public class ConversorTemperaturaTest {
    // Marca el método como prueba unitaria ejecutable
    @Test
    // Comprueba que 20 ºC se convierten exactamente en 68 ºF
    public void probarConversionVeinteGrados() {
        // Preparamos el objeto que queremos probar
        ConversorTemperatura conv = new ConversorTemperatura();
        // Verificamos que al pasarle 20.0 devuelve exactamente 68.0
        assertEquals(68.0, conv.celsiusAFahrenheit(20.0));
        // Cierra la primera prueba
    }

    // Segunda prueba unitaria para comprobar el punto de congelación (0 ºC = 32
    // ºF)
    @Test
    // Comprueba un segundo caso importante
    public void probarConversionCeroGrados() {
        // Preparamos el objeto conversor
        ConversorTemperatura conv = new ConversorTemperatura();
        // Verificamos que 0 grados Celsius devuelven exactamente 32.0 Fahrenheit
        assertEquals(32.0, conv.celsiusAFahrenheit(0.0));
        // Cierra la segunda prueba
    }
    // Cierra la clase ConversorTemperaturaTest
}