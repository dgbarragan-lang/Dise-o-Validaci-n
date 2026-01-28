package com.ejemplo;

/**
 * Clase Calculadora con operaciones matemáticas básicas.
 * Incluye operaciones de suma, resta, multiplicación, división,
 * verificación de números pares, factorial y potencia.
 */
public class Calculadora {
    
    /**
     * Suma dos números enteros.
     * @param a Primer número
     * @param b Segundo número
     * @return Resultado de la suma
     */
    public int sumar(int a, int b) {
        return a + b;
    }
    
    /**
     * Resta dos números enteros.
     * @param a Minuendo
     * @param b Sustraendo
     * @return Resultado de la resta
     */
    public int restar(int a, int b) {
        return a - b;
    }
    
    /**
     * Multiplica dos números enteros.
     * @param a Primer factor
     * @param b Segundo factor
     * @return Producto de la multiplicación
     */
    public int multiplicar(int a, int b) {
        return a * b;
    }
    
    /**
     * Divide dos números enteros.
     * @param a Dividendo
     * @param b Divisor
     * @return Cociente de la división como double
     * @throws IllegalArgumentException si el divisor es cero
     */
    public double dividir(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("No se puede dividir por cero");
        }
        return (double) a / b;
    }
    
    /**
     * Determina si un número es par.
     * @param numero Número a evaluar
     * @return true si el número es par, false si es impar
     */
    public boolean esPar(int numero) {
        return numero % 2 == 0;
    }
    
    /**
     * Calcula el factorial de un número.
     * @param n Número para calcular factorial (0 ≤ n ≤ 20)
     * @return Factorial de n
     * @throws IllegalArgumentException si n es negativo o mayor a 20
     */
    public long factorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("El factorial no está definido para números negativos");
        }
        if (n > 20) {
            throw new IllegalArgumentException("El factorial de números mayores a 20 excede la capacidad de long");
        }
        if (n == 0 || n == 1) {
            return 1;
        }
        
        long resultado = 1;
        for (int i = 2; i <= n; i++) {
            resultado *= i;
        }
        return resultado;
    }
    
    /**
     * Calcula la potencia de un número.
     * @param base Base de la potencia
     * @param exponente Exponente (puede ser negativo)
     * @return Resultado de la potencia
     */
    public double potencia(double base, int exponente) {
        if (exponente == 0) {
            return 1;
        }
        
        double resultado = 1;
        int expAbs = Math.abs(exponente);
        
        for (int i = 0; i < expAbs; i++) {
            resultado *= base;
        }
        
        return exponente > 0 ? resultado : 1 / resultado;
    }
    
    /**
     * Calcula el máximo común divisor de dos números.
     * @param a Primer número
     * @param b Segundo número
     * @return Máximo común divisor
     */
    public int mcd(int a, int b) {
        a = Math.abs(a);
        b = Math.abs(b);
        
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
    
    /**
     * Calcula el mínimo común múltiplo de dos números.
     * @param a Primer número
     * @param b Segundo número
     * @return Mínimo común múltiplo
     */
    public int mcm(int a, int b) {
        if (a == 0 || b == 0) {
            return 0;
        }
        return Math.abs(a * b) / mcd(a, b);
    }
}