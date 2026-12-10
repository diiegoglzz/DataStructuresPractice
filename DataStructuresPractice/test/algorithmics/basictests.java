package algorithmics;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class basictests {
	 private Algorithms algo;
	 
	    @BeforeEach
	    void setUp() {
	        algo = new Algorithms();
	    }
	 
	    // ---------- factorial ----------
	 
	    @Test
	    void factorialOfZeroIsOne() {
	        assertEquals(1, algo.factorial(0));
	    }
	 
	    @Test
	    void factorialOfOneIsOne() {
	        assertEquals(1, algo.factorial(1));
	    }
	 
	    @Test
	    void factorialOfFive() {
	        assertEquals(120, algo.factorial(5));
	    }
	 
	    @Test
	    void factorialOfSeven() {
	        assertEquals(5040, algo.factorial(7));
	    }
	 
	    // ---------- isOdd ----------
	 
	    @Test
	    void oneIsOdd() {
	        assertTrue(algo.isOdd(1));
	    }
	 
	    @Test
	    void twoIsNotOdd() {
	        assertFalse(algo.isOdd(2));
	    }
	 
	    @Test
	    void sevenIsOdd() {
	        assertTrue(algo.isOdd(7));
	    }
	 
	    @Test
	    void tenIsNotOdd() {
	        assertFalse(algo.isOdd(10));
	    }
	 
	    @Test
	    void fifteenIsOdd() {
	        assertTrue(algo.isOdd(15));
	    }
	 
	    // ---------- fibonacci (recursivo) ----------
	    // Convención usada en el código: fibonacci(0) = 1, fibonacci(1) = 1
	 
	    @Test
	    void fibonacciBaseCaseZero() {
	        assertEquals(1, algo.fibonacci(0));
	    }
	 
	    @Test
	    void fibonacciBaseCaseOne() {
	        assertEquals(1, algo.fibonacci(1));
	    }
	 
	    @Test
	    void fibonacciIndexTwo() {
	        assertEquals(2, algo.fibonacci(2));
	    }
	 
	    @Test
	    void fibonacciIndexFive() {
	        assertEquals(8, algo.fibonacci(5));
	    }
	 
	    @Test
	    void fibonacciIndexSeven() {
	        assertEquals(21, algo.fibonacci(7));
	    }
	 
	    // ---------- division ----------
	 
	    @Test
	    void divisionExact() {
	        assertEquals(5, algo.division(10, 2));
	    }
	 
	    @Test
	    void divisionWithRemainderTruncates() {
	        assertEquals(3, algo.division(7, 2));
	    }
	 
	    @Test
	    void divisionDividendSmallerThanDivisor() {
	        assertEquals(0, algo.division(3, 10));
	    }
	 
	    @Test
	    void divisionOfZero() {
	        assertEquals(0, algo.division(0, 5));
	    }
	 
	    @Test
	    void divisionByOne() {
	        assertEquals(9, algo.division(9, 1));
	    }
	 
	    // ---------- remainder ----------
	    // NOTA: remainder llama internamente a division(dividend - divisor, divisor)
	    // en lugar de llamarse a sí mismo, por lo que en la práctica devuelve el
	    // cociente de una división desplazada y no el resto real salvo en casos
	    // muy concretos. Los tests están escritos con el resultado matemáticamente
	    // correcto: si fallan, es probable que sea por ese bug, no por el test.
	 
	    @Test
	    void remainderDividendSmallerThanDivisor() {
	        assertEquals(3, algo.remainder(3, 10));
	    }
	 
	    @Test
	    void remainderExactDivisionIsZero() {
	        assertEquals(0, algo.remainder(10, 5));
	    }
	 
	    @Test
	    void remainderSimpleCase() {
	        assertEquals(1, algo.remainder(7, 3));
	    }
	 
	    @Test
	    void remainderAnotherCase() {
	        // 10 % 3 = 1 matemáticamente
	        assertEquals(1, algo.remainder(10, 3));
	    }
	 
	    // ---------- fibonacciNR (iterativo) ----------
	    // NOTA: el bucle actualiza "actual" tras haber sobrescrito "anterior" con
	    // su valor, así que a partir de index = 3 deja de coincidir con la
	    // definición matemática de Fibonacci. Se mantienen los tests con el valor
	    // correcto para detectarlo.
	 
	    @Test
	    void fibonacciNRBaseCaseZero() {
	        assertEquals(1, algo.fibonacciNR(0));
	    }
	 
	    @Test
	    void fibonacciNRBaseCaseOne() {
	        assertEquals(1, algo.fibonacciNR(1));
	    }
	 
	    @Test
	    void fibonacciNRIndexTwo() {
	        assertEquals(2, algo.fibonacciNR(2));
	    }
	 
	    @Test
	    void fibonacciNRIndexThree() {
	        // fibonacci(3) = 3 según la definición usada en el resto de la clase
	        assertEquals(3, algo.fibonacciNR(3));
	    }
	 
	    @Test
	    void fibonacciNRIndexFour() {
	        assertEquals(5, algo.fibonacciNR(4));
	    }
	 
	    // ---------- isSymmetric ----------
	 
	    @Test
	    void oneByOneMatrixIsSymmetric() {
	        int[][] matrix = {{5}};
	        assertTrue(algo.isSymmetric(matrix));
	    }
	 
	    @Test
	    void symmetricTwoByTwoMatrix() {
	        int[][] matrix = {
	            {1, 2},
	            {2, 1}
	        };
	        assertTrue(algo.isSymmetric(matrix));
	    }
	 
	    @Test
	    void asymmetricTwoByTwoMatrix() {
	        int[][] matrix = {
	            {1, 2},
	            {3, 1}
	        };
	        assertFalse(algo.isSymmetric(matrix));
	    }
	 
	    @Test
	    void symmetricThreeByThreeMatrix() {
	        int[][] matrix = {
	            {1, 2, 3},
	            {2, 4, 5},
	            {3, 5, 6}
	        };
	        assertTrue(algo.isSymmetric(matrix));
	    }
	 
	    @Test
	    void asymmetricThreeByThreeMatrix() {
	        int[][] matrix = {
	            {1, 2, 3},
	            {4, 5, 6},
	            {7, 8, 9}
	        };
	        assertFalse(algo.isSymmetric(matrix));
	    }
	 
	    @Test
	    void symmetricMatrixWithNegativeAndRepeatedValues() {
	        int[][] matrix = {
	            {0, -1, 4},
	            {-1, 2, 0},
	            {4, 0, 9}
	        };
	        assertTrue(algo.isSymmetric(matrix));
	    }
}
