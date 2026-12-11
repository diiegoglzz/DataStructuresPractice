package queue;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class GetNumberOfElementsSmallerThanAt {
    @Test
    void test(){
        MinimumBinaryHeap<Integer> heap = new MinimumBinaryHeap<>(11);

        Integer[] initialArray = {1, 3, 2, 7, 5, 4, 6, 9, 8, 10, 14};
        heap.setHeap(initialArray);
        assertEquals(1, heap.getNumberOfElementsSmallerThanAt(2, 0));
        assertEquals(0, heap.getNumberOfElementsSmallerThanAt(1, 0));
        assertEquals(1, heap.getNumberOfElementsSmallerThanAt(3, 1));
        assertEquals(2, heap.getNumberOfElementsSmallerThanAt(5, 1));

        assertThrows(IllegalArgumentException.class, () -> heap.getNumberOfElementsGreaterThanAt(1, -1));
        assertThrows(NullPointerException.class, () -> heap.getNumberOfElementsGreaterThanAt(null, 1));

        Integer[] emptyArray = {};
        heap.setHeap(emptyArray);
        assertEquals(0, heap.getNumberOfElementsGreaterThanAt(1, 1));
    }
}
