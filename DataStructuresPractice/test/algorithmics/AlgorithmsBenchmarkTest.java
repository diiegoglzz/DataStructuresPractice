package algorithmics;

import org.junit.jupiter.api.Test;

class AlgorithmsBenchmarkTest {

	/**
	 * Test para el calculo del tiempo de ejecucion del algoritmo implementado en el metodo "testMethod" de la clase "Algorithms"
	 */
	@Test
	void exampleTest() {
		AlgorithmsBenchmark ab = new AlgorithmsBenchmark();
		ab.testFinal("miPruebaA.txt", 0, 100, 5, "algorithmics.Algorithmics", "pot4");
	}

}

