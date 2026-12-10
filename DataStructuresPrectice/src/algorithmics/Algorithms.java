package algorithmics;

import java.util.Arrays;

public class Algorithms {
	private static final long SLEEP_TIME = 1;

	public static void doNothing() {
		try {
			Thread.sleep(SLEEP_TIME);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}
	
	public int factorial(int n) {
	
		if (n == 1 || n == 0) return 1;
		
		return n * factorial(n-1);
	}
	
	public boolean isOdd(int n) {
		
		if (n == 1) return true;
		if (n == 2) return false;
		
		return isOdd(n - 2);
	}
	
	public int fibonacci(int index) {
		
		if (index == 0 || index == 1) return 1 ;
		
		return fibonacci(index - 1) + fibonacci(index - 2);
	}
	
	public int division(int dividend, int divisor) {
		
		if (dividend < divisor) return 0;
		
		return 1 + division(dividend - divisor, divisor);
		
	}
	
	public int remainder(int dividend, int divisor) {
		
		if (dividend < divisor) return dividend;
		
		return remainder(dividend - divisor, divisor);
		
	}
	
	public int fibonacciNR(int index) {
		int anterior = 1;
		int actual = 1;

		for (int i = 0; i < index; i++) {
			int sum = anterior;
			anterior = actual;
			actual = actual + sum;
		}
		
		return anterior;
	}
	
	public boolean isSymmetric(int[][] matrix) {
	    if (matrix.length == 1 && matrix[0].length == 1) return true;

	    if (!Arrays.equals(matrix[0], Arrays.stream(matrix).mapToInt(fila -> fila[0]).toArray())) {
	        return false;
	    }
	    
	    int[][] filasRestantes = Arrays.copyOfRange(matrix, 1, matrix.length);
	    int[][] submatriz = Arrays.stream(filasRestantes).map(fila -> Arrays.copyOfRange(fila, 1, fila.length))
	    		.toArray(int[][]::new);
	    
	    return isSymmetric(submatriz);
	}
	

	public void complexity1(int n) {
		doNothing();
	}
	
	/*
	 * Linear complexity
	 */
	public void linearComplexity(int n) {
		int i = 0;
		while (i < n) {
			doNothing();
			i++;
		}
	}
	
	/*
	 * Square complexity
	 * Cubic would be the same but with another nested loop
	 */
	public void squareComplexity(int n) {
	    for (int i = 0; i < n; i++) {
	        for (int j = 0; j < n; j++) {
	            doNothing();
	        }
	    }
	}
	
	/*
	 * Logarithm complexity
	 */
	public void logComplexity(int n) {
		for (int i = 1; i < n; n*=2) {
			doNothing();
		}
	}
	
	/*
	 * Exponential complexity
	 */
	public int expComplexity(int n) {
		if (n <= 1) {
			doNothing();
			return 1;
		}
		
		doNothing();
		return expComplexity(n - 1) + expComplexity(n - 1);
	}
	
	/**
	 * One recursive call decreasing linearly
	 */
	public int pot1(int n) {
		if (n == 0) return 1;
		doNothing();
		return 2 * pot1(n - 1);
	}
	
	/**
	 * One recursive call descending more quickly
	 */
	public int pot2(int n) {
		if (n == 0) return 1;
		
		int mitad = pot2(n/2);
		doNothing();
		if ((n%2) == 0) {
			return mitad*mitad;
		}
		else {
			return 2*mitad*mitad;
		}
	}
	
	/**
	 * Two recursive calls decreasing linearly
	 */
	public int pot3(int n) {
		if (n == 0) return 1;
		doNothing();
		return pot3(n-1) + pot3(n-1);
	}
	
	/**
	 * Two recursive calls decreasing more quickly
	 */
	public int pot4(int n) {
		if (n == 0) return 1;
		
		if ((n%2) == 0) {
			doNothing(); 
			return pot4(n/2)*pot4(n/2);
		}
		else {
			doNothing();
			return 2*pot4(n/2)*pot4(n/2);
		}
	}
}
