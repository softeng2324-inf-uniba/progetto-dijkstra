package it.uniba.app;

import it.uniba.application_package.Entity.Coordinate;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CoordinateTest {

    @Test
    void testCoordinateValid() {
        Coordinate coord = new Coordinate(1, 1);
        assertEquals(1, coord.getX());
        assertEquals(1, coord.getY());
    }

    @Test
    void testCoordinateInvalid() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Coordinate(10, 10);
        });
    }

    @Test
    void testCoordinateFromStringValid() {
        Coordinate coord = new Coordinate("a1");
        assertEquals(0, coord.getX());
        assertEquals(0, coord.getY());
    }

    @Test
    void testCoordinateFromStringInvalid() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Coordinate("z9");
        });
    }

    @Test
    void testCalcolaDistanza() {
        Coordinate c1 = new Coordinate(0, 0);
        Coordinate c2 = new Coordinate(3, 4);
        assertEquals(5.0, Coordinate.calcolaDistanza(c1, c2));
    }
}
