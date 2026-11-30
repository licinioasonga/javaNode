package com.cursojava;

public class ConversorTemperatura {
    // Método que aplica la fórmula matemática oficial: (Celsius * 9 / 5) + 32
    // Recibe los grados centígrados por parámetro
    public double celsiusAFahrenheit(double celsius) {
        // Calcula y devuelve los grados Fahrenheit equivalentes
        return (celsius * 9.0 / 5.0) + 32.0;
        // Cierra el método celsiusAFahrenheit
    }

    // Método main para ejecución manual tradicional
    public static void main(String[] args) {
        // Instanciamos el conversor
        ConversorTemperatura conv = new ConversorTemperatura();
        // Muestra 68.0
        System.out.println("20 grados Celsius equivalen a "
                + conv.celsiusAFahrenheit(20.0) + " grados Fahrenheit.");
        // Cierra el método main
    }
    // Cierra la clase ConversorTemperatura
}
