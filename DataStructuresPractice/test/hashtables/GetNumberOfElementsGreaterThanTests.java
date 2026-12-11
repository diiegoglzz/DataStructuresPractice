package hashtables;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class GetNumberOfElementsGreaterThanTests {
    @Test
    void test(){
        HashTable<Integer> table = new ClosedHashTable<>(5, HashStrategy.LINEAR_PROBING);

        assertEquals(0, table.getNumberOfElementsGreaterThan(1));

        table.add(5);
        table.add(10);
        assertEquals(1, table.getNumberOfElementsGreaterThan(5));
        assertEquals(2, table.getNumberOfElementsGreaterThan(1));

        table.remove(10);
        assertEquals(0, table.getNumberOfElementsGreaterThan(5));

        assertThrows(NullPointerException.class, () -> table.getNumberOfElementsGreaterThan(null));
    }
}
