package queue;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class GetIndexOfSmallestElementAtLevel {
    @Test
    void test(){
        MinimumBinaryHeap<Integer> heap = new MinimumBinaryHeap<>(7);

        Integer[] initialArray = {1, 3, 2, 5, 6, 4, 7};
        heap.setHeap(initialArray);

        assertEquals(0, heap.getIndexOfSmallestElementAtLevel(0));
        assertEquals(2, heap.getIndexOfSmallestElementAtLevel(1));
        assertEquals(5, heap.getIndexOfSmallestElementAtLevel(2));
        assertEquals(-1, heap.getIndexOfSmallestElementAtLevel(4));

        assertThrows(IllegalArgumentException.class, () -> heap.getIndexOfSmallestElementAtLevel(-1));

        Integer[] emptyArray = {};
        heap.setHeap(emptyArray);

        assertEquals(-1, heap.getIndexOfSmallestElementAtLevel(0));
    }
}
