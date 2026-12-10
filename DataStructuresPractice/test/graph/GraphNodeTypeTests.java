package graph;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import graph.exceptions.ElementNotPresentException;

class GraphNodeTypeTests {

	private BasicGraph<Character> graph;

	@BeforeEach
	void setUp() {
		// Assumes A, B and C exist and start with no edges between them
		graph = GraphTestHelper.createCharacterGraphWithIsolatedNodes();
	}

	// ---------- isSourceNode ----------

	@Test
	void testIsSourceNodeValidation() {
		assertThrows(NullPointerException.class, () -> graph.isSourceNode(null));
		assertThrows(ElementNotPresentException.class, () -> graph.isSourceNode('x'));
	}

	@Test
	void testIsSourceNodeOperations() {
		// Isolated node: no outgoing edges, so it is not a source
		assertFalse(graph.isSourceNode('A'));

		// A -> B: A only has outgoing edges
		graph.addEdge('A', 'B', 1.0);
		assertTrue(graph.isSourceNode('A'));
		assertFalse(graph.isSourceNode('B')); // only incoming

		// A -> C as well: still a source
		graph.addEdge('A', 'C', 1.0);
		assertTrue(graph.isSourceNode('A'));

		// C -> A: A now has an incoming edge, so it is no longer a source
		graph.addEdge('C', 'A', 1.0);
		assertFalse(graph.isSourceNode('A'));
	}

	@Test
	void testIsSourceNodeIncomingEdgeAfterOutgoing() {
		// Regression: an outgoing edge at a low index must not hide a later incoming edge
		graph.addEdge('A', 'B', 1.0);
		graph.addEdge('C', 'A', 1.0);
		assertFalse(graph.isSourceNode('A'));
	}

	@Test
	void testIsSourceNodeAfterRemovingIncomingEdge() {
		graph.addEdge('A', 'B', 1.0);
		graph.addEdge('C', 'A', 1.0);
		assertFalse(graph.isSourceNode('A'));

		graph.removeEdge('C', 'A');
		assertTrue(graph.isSourceNode('A'));
	}

	// ---------- isGrainNode ----------

	@Test
	void testIsGrainNodeValidation() {
		assertThrows(NullPointerException.class, () -> graph.isGrainNode(null));
		assertThrows(ElementNotPresentException.class, () -> graph.isGrainNode('x'));
	}

	@Test
	void testIsGrainNodeOperations() {
		// Isolated node: no incoming edges, so it is not a grain node
		assertFalse(graph.isGrainNode('B'));

		// A -> B: B only has incoming edges
		graph.addEdge('A', 'B', 1.0);
		assertTrue(graph.isGrainNode('B'));
		assertFalse(graph.isGrainNode('A')); // only outgoing

		// C -> B as well: still a grain node
		graph.addEdge('C', 'B', 1.0);
		assertTrue(graph.isGrainNode('B'));

		// B -> A: B now has an outgoing edge, so it is no longer a grain node
		graph.addEdge('B', 'A', 1.0);
		assertFalse(graph.isGrainNode('B'));
	}

	@Test
	void testIsGrainNodeOutgoingEdgeAfterIncoming() {
		// Regression: an incoming edge at a low index must not hide a later outgoing edge
		graph.addEdge('A', 'B', 1.0);
		graph.addEdge('B', 'C', 1.0);
		assertFalse(graph.isGrainNode('B'));
	}

	@Test
	void testIsGrainNodeAfterRemovingOutgoingEdge() {
		graph.addEdge('A', 'B', 1.0);
		graph.addEdge('B', 'C', 1.0);
		assertFalse(graph.isGrainNode('B'));

		graph.removeEdge('B', 'C');
		assertTrue(graph.isGrainNode('B'));
	}

	// ---------- isIsolated ----------

	@Test
	void testIsIsolatedValidation() {
		assertThrows(NullPointerException.class, () -> graph.isIsolated(null));
		assertThrows(ElementNotPresentException.class, () -> graph.isIsolated('x'));
	}

	@Test
	void testIsIsolatedOperations() {
		// No edges at all
		assertTrue(graph.isIsolated('A'));
		assertTrue(graph.isIsolated('B'));
		assertTrue(graph.isIsolated('C'));

		// A -> B: A and B are connected, C is still isolated
		graph.addEdge('A', 'B', 1.0);
		assertFalse(graph.isIsolated('A')); // outgoing
		assertFalse(graph.isIsolated('B')); // incoming
		assertTrue(graph.isIsolated('C'));
	}

	@Test
	void testIsIsolatedMixedNodeIsNotIsolated() {
		// A -> B -> C: B has incoming and outgoing edges
		graph.addEdge('A', 'B', 1.0);
		graph.addEdge('B', 'C', 1.0);
		assertFalse(graph.isIsolated('B'));
	}

	@Test
	void testIsIsolatedAfterRemovingEdges() {
		graph.addEdge('A', 'B', 1.0);
		assertFalse(graph.isIsolated('A'));
		assertFalse(graph.isIsolated('B'));

		graph.removeEdge('A', 'B');
		assertTrue(graph.isIsolated('A'));
		assertTrue(graph.isIsolated('B'));
	}

	// ---------- Interaction between the three ----------

	@Test
	void testNodeTypesAreMutuallyExclusive() {
		// A -> B -> C
		graph.addEdge('A', 'B', 1.0);
		graph.addEdge('B', 'C', 1.0);

		// A: source only
		assertTrue(graph.isSourceNode('A'));
		assertFalse(graph.isGrainNode('A'));
		assertFalse(graph.isIsolated('A'));

		// B: mixed, none of the three
		assertFalse(graph.isSourceNode('B'));
		assertFalse(graph.isGrainNode('B'));
		assertFalse(graph.isIsolated('B'));

		// C: grain only
		assertFalse(graph.isSourceNode('C'));
		assertTrue(graph.isGrainNode('C'));
		assertFalse(graph.isIsolated('C'));
	}

	@Test
	void testIsolatedNodeIsNeitherSourceNorGrain() {
		assertTrue(graph.isIsolated('A'));
		assertFalse(graph.isSourceNode('A'));
		assertFalse(graph.isGrainNode('A'));
	}

	@Test
	void testNodeTypesAfterRemovingNode() {
		// A -> B -> C; removing B leaves A and C with no edges
		graph.addEdge('A', 'B', 1.0);
		graph.addEdge('B', 'C', 1.0);
		assertTrue(graph.removeNode('B'));

		assertTrue(graph.isIsolated('A'));
		assertTrue(graph.isIsolated('C'));
		assertFalse(graph.isSourceNode('A'));
		assertFalse(graph.isGrainNode('C'));

		// The removed node no longer exists
		assertThrows(ElementNotPresentException.class, () -> graph.isIsolated('B'));
	}

	// ---------- Self-loops (remove if your addEdge rejects loops) ----------

	@Test
	void testSelfLoopNode() {
		graph.addEdge('A', 'A', 1.0);

		// A self-loop is both an incoming and an outgoing edge
		assertFalse(((MatrixGraph<Character>) graph).isSourceNode('A'));
		assertFalse(graph.isGrainNode('A'));
		assertFalse(graph.isIsolated('A'));
	}
}