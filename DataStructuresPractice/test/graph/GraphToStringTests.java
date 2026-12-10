package graph;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class GraphToStringTests {

	private BasicGraph<Character> graph;

	@BeforeEach
	void setUp() {
		// Asume que A, B y C existen y empiezan sin aristas
		graph = GraphTestHelper.createCharacterGraphWithIsolatedNodes();
	}

	/** Devuelve la línea "Nodes: [...]" del toString. */
	private String nodesLine(BasicGraph<Character> g) {
		return g.toString().split("\n")[0];
	}

	// ---------- Formato exacto ----------

	@Test
	void testToStringExactFormat() {
		MatrixGraph<Character> g = new MatrixGraph<>(3);
		g.addNode('A');
		g.addNode('B');
		g.addEdge('A', 'B', 2.0);

		String expected =
				"Nodes: [A, B]\n"
				+ "\n"
				+ "Edges (row = origin, column = destination):\n"
				+ "      |      A      B\n"
				+ "    A |  false   true\n"
				+ "    B |  false  false\n"
				+ "\n"
				+ "Weights (row = origin, column = destination):\n"
				+ "      |      A      B\n"
				+ "    A |      -    2.0\n"
				+ "    B |      -      -\n";

		assertEquals(expected, g.toString());
	}

	@Test
	void testToStringEmptyGraph() {
		MatrixGraph<Character> empty = new MatrixGraph<>(5);

		String result = assertDoesNotThrow(() -> empty.toString());
		assertEquals("Nodes: []", result.split("\n")[0]);
		assertFalse(result.contains("null"));
	}

	@Test
	void testToStringGraphWithOneNode() {
		MatrixGraph<Character> g = new MatrixGraph<>(2);
		g.addNode('A');

		String result = g.toString();
		assertEquals("Nodes: [A]", result.split("\n")[0]);
		assertTrue(result.contains("false"));
	}

	// ---------- Propiedades generales ----------

	@Test
	void testToStringNeverReturnsNullOrEmpty() {
		String result = graph.toString();
		assertNotNull(result);
		assertFalse(result.isBlank());
	}

	@Test
	void testToStringListsAllNodes() {
		String nodes = nodesLine(graph);

		assertTrue(nodes.startsWith("Nodes: ["));
		assertTrue(nodes.contains("A"));
		assertTrue(nodes.contains("B"));
		assertTrue(nodes.contains("C"));
	}

	@Test
	void testToStringDoesNotPrintUnusedSlots() {
		// Las posiciones del array por encima de size no son nodos
		assertFalse(graph.toString().contains("null"));
	}

	@Test
	void testToStringIsConsistentAcrossCalls() {
		graph.addEdge('A', 'C', 3.0);

		// toString no debe modificar el estado del grafo
		assertEquals(graph.toString(), graph.toString());
		assertTrue(graph.existsEdge('A', 'C'));
	}

	// ---------- Aristas y pesos ----------

	@Test
	void testToStringShowsEdgeWeight() {
		graph.addEdge('A', 'B', 2.5);

		String result = graph.toString();
		assertTrue(result.contains("2.5"));
		assertTrue(result.contains("true"));
	}

	@Test
	void testToStringChangesWhenEdgeIsAdded() {
		String before = graph.toString();
		graph.addEdge('A', 'B', 2.0);

		assertNotEquals(before, graph.toString());
	}

	@Test
	void testToStringAfterRemovingEdgeDoesNotShowOldWeight() {
		graph.addEdge('A', 'B', 7.5);
		assertTrue(graph.toString().contains("7.5"));

		graph.removeEdge('A', 'B');
		assertFalse(graph.toString().contains("7.5"));
	}

	@Test
	void testToStringReturnsToOriginalAfterAddAndRemove() {
		String before = graph.toString();

		graph.addEdge('A', 'B', 2.0);
		graph.removeEdge('A', 'B');

		assertEquals(before, graph.toString());
	}

	@Test
	void testToStringDuplicateEdgeKeepsOriginalWeight() {
		graph.addEdge('A', 'B', 2.0);
		graph.addEdge('A', 'B', 9.0); // duplicado, se ignora

		String result = graph.toString();
		assertTrue(result.contains("2.0"));
		assertFalse(result.contains("9.0"));
	}

	@Test
	void testToStringDistinguishesDirection() {
		graph.addEdge('A', 'B', 1.0);
		String ab = graph.toString();

		graph.removeEdge('A', 'B');
		graph.addEdge('B', 'A', 1.0);
		String ba = graph.toString();

		// A -> B y B -> A deben imprimirse de forma distinta
		assertNotEquals(ab, ba);
	}

	@Test
	void testToStringSelfLoop() {
		graph.addEdge('A', 'A', 1.5);

		assertDoesNotThrow(() -> graph.toString());
		assertTrue(graph.toString().contains("1.5"));
	}

	// ---------- Interacción con removeNode ----------

	@Test
	void testToStringAfterRemovingNode() {
		graph.addEdge('A', 'B', 4.5);
		graph.addEdge('B', 'C', 6.5);
		assertTrue(graph.removeNode('B'));

		String result = graph.toString();

		// B ya no aparece como nodo y sus aristas tampoco
		assertFalse(nodesLine(graph).contains("B"));
		assertFalse(result.contains("4.5"));
		assertFalse(result.contains("6.5"));
		assertFalse(result.contains("null"));
	}

	@Test
	void testToStringAfterRemovingAndAddingNode() {
		graph.addEdge('A', 'B', 4.5);
		assertTrue(graph.removeNode('B'));
		assertTrue(graph.addNode('Z'));

		// Z reutiliza el hueco de B y no debe heredar sus aristas
		String result = graph.toString();
		assertTrue(nodesLine(graph).contains("Z"));
		assertFalse(result.contains("4.5"));
	}
}