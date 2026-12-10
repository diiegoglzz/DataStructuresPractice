package hashtables;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class DynamicResizingTests {

	final static Status E = Status.EMPTY;
	final static Status V = Status.VALID;
	final static Status D = Status.DELETED;
	final static Integer N = null;

	final static double MIN_LOAD_FACTOR = 0.15;
	final static double MAX_LOAD_FACTOR = 0.5;
	final double DELTA = 0.0001;

	@Test
	void basicResizingTests() {
		// Only upper resizing. No inverse resizing.

		HashTable<Integer> table = new ClosedHashTable<Integer>(5, HashStrategy.LINEAR_PROBING, MAX_LOAD_FACTOR);

		// Fill to just below the load factor threshold.
		table.add(5);
		table.add(10);

		Status[] statuses = { V, V, E, E, E };
		Integer[] elements = { 5, 10, N, N, N };

		assertEquals(2, table.getElementNumber());
		assertEquals(5, table.getCapacityB());
		assertEquals(2 / 5.0, table.getLoadFactor(), DELTA);
		assertEquals(TestHelper.expectedHashTableNodes(statuses, elements), table.toString());

		// Add one more element to trigger resizing.
		table.add(15);

		// Resizing should be next prime to capacity * 2 = 10 -> 11
		statuses = new Status[] { E, E, E, E, V, V, E, E, E, E, V };
		elements = new Integer[] { N, N, N, N, 15, 5, N, N, N, N, 10 };

		assertEquals(3, table.getElementNumber());
		assertEquals(11, table.getCapacityB());
		assertEquals(3 / 11.0, table.getLoadFactor(), DELTA);
		assertEquals(TestHelper.expectedHashTableNodes(statuses, elements), table.toString());

		// Add two more elements. Should not resize yet.
		table.add(11);
		table.add(22);

		// Should keep same size.
		statuses = new Status[] { V, V, E, E, V, V, E, E, E, E, V };
		elements = new Integer[] { 11, 22, N, N, 15, 5, N, N, N, N, 10 };

		assertEquals(5, table.getElementNumber());
		assertEquals(11, table.getCapacityB());
		assertEquals(5 / 11.0, table.getLoadFactor(), DELTA);
		assertEquals(TestHelper.expectedHashTableNodes(statuses, elements), table.toString());

		// Adding one element should trigger resizing.
		table.add(33);

		// Resizing should be next prime to capacity * 2 = 22 -> 23
		statuses = new Status[] { E, E, E, E, E, V, E, E, E, E, V, V, V, E, E, V, E, E, E, E, E, E, V };
		elements = new Integer[] { N, N, N, N, N, 5, N, N, N, N, 33, 11, 10, N, N, 15, N, N, N, N, N, N, 22 };

		assertEquals(6, table.getElementNumber());
		assertEquals(23, table.getCapacityB());
		assertEquals(6 / 23.0, table.getLoadFactor(), DELTA);
		assertEquals(TestHelper.expectedHashTableNodes(statuses, elements), table.toString());

		// Remove elements. No inverse resizing should occur.
		table.remove(5);
		table.remove(10);
		table.remove(15);
		table.remove(11);
		table.remove(22);
		table.remove(33);

		statuses = new Status[] { E, E, E, E, E, D, E, E, E, E, D, D, D, E, E, D, E, E, E, E, E, E, D };
		elements = new Integer[] { N, N, N, N, N, 5, N, N, N, N, 33, 11, 10, N, N, 15, N, N, N, N, N, N, 22 };
		assertEquals(0, table.getElementNumber());
		assertEquals(23, table.getCapacityB());
		assertEquals(0.0, table.getLoadFactor(), DELTA);
		assertEquals(TestHelper.expectedHashTableNodes(statuses, elements), table.toString());
	}


}
