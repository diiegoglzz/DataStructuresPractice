package hashtables;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class GetNumberOfElementsAtEvenIndexesTests {
    @Test
    void test(){
        HashTable<Integer> table = new ClosedHashTable<>(5, HashStrategy.LINEAR_PROBING);

        table.add(5);
        table.add(10);
        assertEquals(1, table.getNumberOfElementsAtEvenIndexes());

        table.add(15);
        assertEquals(2, table.getNumberOfElementsAtEvenIndexes());

        table.add(20);
        assertEquals(2, table.getNumberOfElementsAtEvenIndexes());

        table.remove(15);
        assertEquals(1, table.getNumberOfElementsAtEvenIndexes());
    }
}
