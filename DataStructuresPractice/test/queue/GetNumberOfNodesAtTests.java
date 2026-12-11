package queue;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class GetNumberOfNodesAtTests {
    @Test
    void test(){
        MinimumBinaryHeap<Integer> heap = new MinimumBinaryHeap<>(7);
        Integer[] initialArray = {2, 5, 3, 8, 7, 4, 6};
        heap.setHeap(initialArray);

        assertEquals(1, heap.getNumberOfNodesAtLevel(0));
        assertEquals(2, heap.getNumberOfNodesAtLevel(1));
        assertEquals(4,heap.getNumberOfNodesAtLevel(2));
        assertEquals(0, heap.getNumberOfNodesAtLevel(3));
        assertEquals(0, heap.getNumberOfNodesAtLevel(10));

        assertThrows(IllegalArgumentException.class, () -> heap.getNumberOfNodesAtLevel(-1));

        Integer[] emptyArray = {};
        heap.setHeap(emptyArray);
        assertEquals(0, heap.getNumberOfNodesAtLevel(1));
        assertEquals(0, heap.getNumberOfNodesAtLevel(2));
        assertEquals(0, heap.getNumberOfNodesAtLevel(0));
    }
}
