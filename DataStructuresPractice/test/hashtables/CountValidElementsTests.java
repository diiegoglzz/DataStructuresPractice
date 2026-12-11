package hashtables;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CountValidElementsTests {
    final static Status E = Status.EMPTY;
    final static Status V = Status.VALID;
    final static Status D = Status.DELETED;
    final static Integer N = null;

    @Test
    void test(){
        HashTable<Integer> table = new ClosedHashTable<>(5, HashStrategy.LINEAR_PROBING);

        assertEquals(0, table.countValidElements());

        table.add(5);
        table.add(10);
        assertEquals(2, table.countValidElements());

        table.add(15);
        assertEquals(3, table.countValidElements());

        table.remove(5);
        assertEquals(2, table.countValidElements());

        table.remove(10);
        assertEquals(1, table.countValidElements());

        table.add(20);
        assertEquals(2, table.countValidElements());
    }
}
