package queue;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class GetNumberOfElementsGreaterThanAt{

    @Test
    void test(){
        MinimumBinaryHeap<Integer> heap = new MinimumBinaryHeap<>(10);

        Integer[] initialArray = {1, 3, 2, 7, 5, 4, 6, 9, 8, 10};
        heap.setHeap(initialArray);

        assertEquals(1, heap.getNumberOfElementsGreaterThanAt(0, 0));
        assertEquals(0, heap.getNumberOfElementsGreaterThanAt(4, 0));
        assertEquals(1, heap.getNumberOfElementsGreaterThanAt(2, 1));
        assertEquals(2, heap.getNumberOfElementsGreaterThanAt(1, 1));
        assertEquals(0, heap.getNumberOfElementsGreaterThanAt(5, 1));
        assertEquals(0, heap.getNumberOfElementsGreaterThanAt(0, 10));

        assertThrows(IllegalArgumentException.class, () -> heap.getNumberOfElementsGreaterThanAt(1, -1));
        assertThrows(NullPointerException.class, () -> heap.getNumberOfElementsGreaterThanAt(null, 1));

        Integer[] emptyArray = {};
        heap.setHeap(emptyArray);
        assertEquals(0, heap.getNumberOfElementsGreaterThanAt(1, 1));
    }
}
