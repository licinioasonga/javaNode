package com.cursojava;

import org.junit.jupiter.api.Test;
// Importamos de forma estática (como vimos el Día 13) el método assertEquals para
// comprobar resultados
import static org.junit.jupiter.api.Assertions.assertEquals;
// Y también assertThrows, para comprobar excepciones
import static org.junit.jupiter.api.Assertions.assertThrows;

// Clase de prueba automática: aquí NO usamos main(), sino métodos marcados con
// @Test
// Define la clase de pruebas (archivo CalculadoraBasicaTest.java en
// src/test/java)
public class CalculadoraBasicaTest {
    // La anotación @Test convierte este método en una prueba automática
    // independiente
    @Test
    // Nombre descriptivo de lo que vamos a verificar en esta primera prueba
    public void probarSuma() {
        // PASO 1: Creamos el objeto de la clase que queremos poner a prueba:
        // Instancia nuestra calculadora en memoria
        CalculadoraBasica calc = new CalculadoraBasica();
        // PASO 2 y 3: Llamamos a calc.sumar(4, 6) y comprobamos con assertEquals
        // que el resultado es exactamente 10:
        // Primer dato entre paréntesis: lo que YO ESPERO que dé (10). Segundo
        // dato: la llamada real al método.
        // Si calc.sumar(4, 6) devuelve 10, la prueba se marca en VERDE (superada)
        assertEquals(10, calc.sumar(4, 6));
        // Cierra la primera prueba probarSuma
    }

    // Segunda prueba automática independiente dentro del mismo archivo
    @Test
    // Verifica que el cálculo de porcentajes funciona sin errores
    public void probarDescuento() {
        // PASO 1: Creamos el objeto calculadora:
        // Instancia la calculadora
        CalculadoraBasica calc = new CalculadoraBasica();
        // PASO 2 y 3: Comprobamos que aplicar un 10% de descuento sobre 100 euros
        // deja el precio en 90.0 euros:
        // Compara el 90.0 esperado con lo que devuelve el método
        assertEquals(90.0, calc.aplicarDescuento(100.0, 10.0));
        // Cierra la segunda prueba probarDescuento
    }

    // Tercera prueba: comprobamos que dividir entre cero lanza la excepción
    @Test
    public void probarDivisionEntreCero() {
        CalculadoraBasica calc = new CalculadoraBasica();
        // assertThrows recibe el tipo de excepción esperado y una lambda (Día 13)
        // con el código que debe lanzarla:
        IllegalArgumentException error = assertThrows(IllegalArgumentException.class,
                // Si NO salta la excepción, la prueba falla en rojo
                () -> calc.dividir(10, 0));
        // Además, comprobamos el mensaje
        assertEquals("No se puede dividir entre cero.", error.getMessage());
        // Cierra la tercera prueba
    }
    // Cierra la clase CalculadoraBasicaTest
}