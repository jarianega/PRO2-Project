import ex3.ArrayBag;
import ex3.Bag;
import ex4.ArrayRing;
import ex4.EmptyRingException;
import ex4.Ring;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class RingTest {
    private Ring<String> ring;

    @BeforeEach
    public void setUp() {
        ring = new ArrayRing<>();
    }

    @Test
    void testAdvance() {
        // arrange
        ring.add("Jan");
        ring.add("Per");
        ring.add("Hans");
        assertEquals("Jan", ring.getCurrentItem());
        // act
        ring.advance();
        // assert
        assertEquals("Per", ring.getCurrentItem());
    }

    @Test
    void testAdvanceWhenLastItem() {
        // arrange
        ring.add("Jan");
        ring.add("Per");
        ring.add("Hans");
        ring.advance();
        ring.advance();
        assertEquals("Hans", ring.getCurrentItem());
        // act
        ring.advance();
        // assert
        assertEquals("Jan", ring.getCurrentItem());
    }

    @Test
    void testGetCurrentItem() {
        // arrange
        ring.add("Jan");
        ring.add("Per");
        ring.add("Hans");
        // act & asser
        assertEquals("Jan", ring.getCurrentItem());
    }

    @Test
    void testAdd() {
        // act
        ring.add("Lis");
        // assert
        assertEquals("Lis", ring.getCurrentItem());
        assertEquals(1, ring.size());
    }

    @Test
    void testRemoveItem() {
        // arrange
        ring.add("Jan");
        ring.add("Per");
        ring.add("Hans");
        // act
        boolean removed = ring.removeItem("Per");
        // assert
        assertTrue(removed);
        assertEquals(2, ring.size());
    }

    @Test
    void testRemoveItemWhenNotFound() {
        // arrange
        ring.add("Jan");
        ring.add("Per");
        ring.add("Hans");
        // act
        boolean removed = ring.removeItem("Berta");
        // assert
        assertFalse(removed);
        assertEquals(3, ring.size());
    }

    @Test
    void testRemoveCurrentItem() {
        // arrange
        ring.add("Jan");
        ring.add("Per");
        ring.add("Hans");
        // act
        String removed = ring.removeCurrentItem();
        // assert
        assertEquals("Jan", removed);
        assertEquals(2, ring.size());
    }

    @Test
    void testRemoveCurrentItemWhenEmpty() {
        Exception exception = assertThrows(EmptyRingException.class, () ->
                ring.removeCurrentItem());
        assertEquals(exception.getMessage(), "The ring is empty");
    }

    @Test
    void testSize() {
        // arrange
        ring.add("Jan");
        ring.add("Per");
        ring.add("Hans");
        // act & assert
        assertEquals(3, ring.size());
    }

    @Test
    void testIsEmpty() {
        // arrange, act & assert
        assertTrue(ring.isEmpty());
    }
}