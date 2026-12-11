package hashtables;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class GetIndexOfTests {
    @Test
    void test(){
        HashTable<Integer> table = new ClosedHashTable<>(5, HashStrategy.LINEAR_PROBING);

        table.add(5);
        table.add(10);
        assertEquals(0, table.getIndexOf(5));
        assertEquals(1, table.getIndexOf(10));
        assertEquals(-1, table.getIndexOf(15));

        table.remove(5);
        assertEquals(-1, table.getIndexOf(5));

        assertThrows(NullPointerException.class, () -> table.getIndexOf(null));
    }
}
