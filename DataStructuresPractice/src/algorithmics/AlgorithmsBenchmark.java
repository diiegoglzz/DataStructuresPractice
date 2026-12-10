package algorithmics;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.lang.reflect.Method;

public class AlgorithmsBenchmark {

	private long testAlgorithm(String className, String methodName, int n) {
		long tInicial = 0, tFinal = 0;

		Class<?> cl;
		try {
			cl = Class.forName("algorithmics.Algorithms");
			Object o = cl.getDeclaredConstructor().newInstance();
			Method m = cl.getMethod(methodName, int.class);

			tInicial = System.currentTimeMillis();
			m.invoke(o, n);
			tFinal = System.currentTimeMillis();

		} catch (Exception e) {
			e.printStackTrace();
		}
		return tFinal - tInicial;
	}

	/**
	 * @param output       Nombre del fichero de salida
	 * @param startN       Valor inicial del parámetro en las pruebas
	 * @param endN         Valor final del parámetro en la pruebas
	 * @param times        Número de veces que se ejecutará la prueba del método
	 *                     para cada valor del parámetro
	 * @param nombreClase  Clase que tiene el método que queremos medir
	 * @param nombreMetodo Método que queremos medir
	 */
	public void testFinal(String output, int startN, int endN, int times, String nombreClase, String nombreMetodo) {
		FileWriter file = null;
		PrintWriter pw;

		try {
			file = new FileWriter(output);
			pw = new PrintWriter(file);

			for (int n = startN; n <= endN; n++) {
				long millis = 0;
				for (int j = 0; j < times; j++) {
					millis += testAlgorithm(nombreClase, nombreMetodo, n);
				}
				pw.println(n + ", " + (millis / times));
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			if (file != null)
				try {
					file.close();
				} catch (IOException e) {
					e.printStackTrace();
				}
		}
	}

}
