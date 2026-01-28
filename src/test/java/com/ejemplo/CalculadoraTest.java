package com.ejemplo;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("✅ Pruebas de la Clase Calculadora")
class CalculadoraTest {
    
    private Calculadora calculadora;
    
    @BeforeEach
    void setUp() {
        calculadora = new Calculadora();
        System.out.println("🔄 Preparando calculadora para pruebas...");
    }
    
    @Nested
    @DisplayName("🧮 Operaciones Aritméticas Básicas")
    class OperacionesBasicas {
        
        @Test
        @DisplayName("Suma de números positivos")
        void testSumarPositivos() {
            assertEquals(8, calculadora.sumar(5, 3));
            assertEquals(15, calculadora.sumar(10, 5));
        }
        
        @Test
        @DisplayName("Suma con números negativos")
        void testSumarNegativos() {
            assertEquals(2, calculadora.sumar(5, -3));
            assertEquals(-8, calculadora.sumar(-5, -3));
        }
        
        @Test
        @DisplayName("Resta básica")
        void testRestar() {
            assertEquals(2, calculadora.restar(5, 3));
            assertEquals(-2, calculadora.restar(3, 5));
        }
        
        @Test
        @DisplayName("Multiplicación básica")
        void testMultiplicar() {
            assertEquals(15, calculadora.multiplicar(5, 3));
            assertEquals(0, calculadora.multiplicar(5, 0));
            assertEquals(-15, calculadora.multiplicar(5, -3));
        }
        
        @ParameterizedTest
        @CsvSource({
            "10, 2, 5.0",
            "9, 3, 3.0",
            "7, 2, 3.5",
            "0, 5, 0.0"
        })
        @DisplayName("División válida parametrizada")
        void testDividirValido(int a, int b, double esperado) {
            assertEquals(esperado, calculadora.dividir(a, b), 0.001);
        }
        
        @Test
        @DisplayName("División por cero - lanza excepción")
        void testDividirPorCero() {
            IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> calculadora.dividir(10, 0)
            );
            assertEquals("No se puede dividir por cero", exception.getMessage());
        }
    }
    
    @Nested
    @DisplayName("🔢 Operaciones Avanzadas")
    class OperacionesAvanzadas {
        
        @ParameterizedTest
        @ValueSource(ints = {2, 4, 6, 8, 10, 0, -2, -4})
        @DisplayName("Verificar números pares")
        void testEsParVerdadero(int numero) {
            assertTrue(calculadora.esPar(numero), numero + " debe ser par");
        }
        
        @ParameterizedTest
        @ValueSource(ints = {1, 3, 5, 7, 9, -1, -3})
        @DisplayName("Verificar números impares")
        void testEsParFalso(int numero) {
            assertFalse(calculadora.esPar(numero), numero + " debe ser impar");
        }
        
        @Test
        @DisplayName("Factorial de números pequeños")
        void testFactorial() {
            assertEquals(1, calculadora.factorial(0));
            assertEquals(1, calculadora.factorial(1));
            assertEquals(2, calculadora.factorial(2));
            assertEquals(6, calculadora.factorial(3));
            assertEquals(24, calculadora.factorial(4));
            assertEquals(120, calculadora.factorial(5));
        }
        
        @Test
        @DisplayName("Factorial de número negativo - lanza excepción")
        void testFactorialNegativo() {
            IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> calculadora.factorial(-5)
            );
            assertEquals("El factorial no está definido para números negativos", exception.getMessage());
        }
        
        @Test
        @DisplayName("Factorial de número muy grande - lanza excepción")
        void testFactorialMuyGrande() {
            IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> calculadora.factorial(25)
            );
            assertTrue(exception.getMessage().contains("excede la capacidad"));
        }
        
        @Test
        @DisplayName("Potencia con exponente positivo")
        void testPotenciaPositiva() {
            assertEquals(8.0, calculadora.potencia(2.0, 3), 0.001);
            assertEquals(1.0, calculadora.potencia(5.0, 0), 0.001);
        }
        
        @Test
        @DisplayName("Potencia con exponente negativo")
        void testPotenciaNegativa() {
            assertEquals(0.5, calculadora.potencia(2.0, -1), 0.001);
            assertEquals(0.125, calculadora.potencia(2.0, -3), 0.001);
        }
    }
    
    @Nested
    @DisplayName("📐 Operaciones Matemáticas")
    class OperacionesMatematicas {
        
        @Test
        @DisplayName("Máximo común divisor")
        void testMcd() {
            assertEquals(6, calculadora.mcd(54, 24));
            assertEquals(1, calculadora.mcd(17, 13));
            assertEquals(5, calculadora.mcd(0, 5));
            assertEquals(5, calculadora.mcd(5, 0));
        }
        
        @Test
        @DisplayName("Mínimo común múltiplo")
        void testMcm() {
            assertEquals(12, calculadora.mcm(4, 6));
            assertEquals(0, calculadora.mcm(0, 5));
            assertEquals(0, calculadora.mcm(5, 0));
        }
    }
    
    @Test
    @DisplayName("🎯 Prueba de integración - múltiples operaciones")
    void testIntegracion() {
        // Configuración
        int a = 12;
        int b = 8;
        
        // Verificaciones
        assertEquals(20, calculadora.sumar(a, b));
        assertEquals(4, calculadora.restar(a, b));
        assertEquals(96, calculadora.multiplicar(a, b));
        assertEquals(1.5, calculadora.dividir(a, b), 0.001);
        assertTrue(calculadora.esPar(a));
        assertTrue(calculadora.esPar(b));
        assertEquals(4, calculadora.mcd(a, b));
        assertEquals(24, calculadora.mcm(a, b));
    }
}