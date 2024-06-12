package it.uniba.app.Entity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import org.junit.jupiter.api.Test;

import it.uniba.application_package.Entity.Coordinate;

class CoordinateTest {
    public static final int CORDX = 3;
    public static final int CORDY = 5;
    public static final int CORDY_2 = 4;
    public static final int CORDY_3 = 3;
    public static final int CORDX_3 = 3;
    public static final int CORDXSBAGLIATA = -1;
    public static final int CORDYSBAGLIATA = 8;
    public static final int CORDILLEGAL = 10;
    public static final Double RESULT = 5.0;

    @Test
    void testCoordinateCostruttoreValideX() {
        int coordXAtteso = CORDX;
        Coordinate coordinate = new Coordinate(CORDY, coordXAtteso);
        assertEquals(coordXAtteso, coordinate.getX(), "La coordinata X dovrebbe essere 3");
    }

    @Test
    void testCoordinateCostruttoreValideY() {
        int coordYAtteso = CORDY;
        Coordinate coordinate = new Coordinate(coordYAtteso, CORDX);
        assertEquals(coordYAtteso, coordinate.getY(), "La coordinata Y dovrebbe essere 5");
    }

    @Test
    void testCoordinateCostruttoreInvalideXThrowsException() {
        int coordXInvalido = CORDXSBAGLIATA;
        String exceptionMessage = null;
        try {
            new Coordinate(0, coordXInvalido);
        } catch (IllegalArgumentException e) {
            exceptionMessage = e.getMessage();
        }
        assertEquals("Coordinate fuori dai limiti", exceptionMessage,
        "Il messaggio dell'eccezione per la coordinata X dovrebbe essere 'Coordinate X fuori dai limiti'");
    }


    @Test
    void testCoordinateCostruttoreInvalideYThrowsException() {
        int coordYInvalido = CORDYSBAGLIATA;
        String exceptionMessage = null;
        try {
            new Coordinate(coordYInvalido, 0);
        } catch (IllegalArgumentException e) {
            exceptionMessage = e.getMessage();
        }
        assertEquals("Coordinate fuori dai limiti", exceptionMessage,
        "Il messaggio dell'eccezione per la coordinata Y dovrebbe essere 'Coordinate Y fuori dai limiti'");
    }

    @Test
    void testCoordinateValidX() {
        Coordinate coord = new Coordinate(1, 1);
        assertEquals(1, coord.getX(), "La coordinata X dovrebbe essere 1");
    }

    @Test
    void testCoordinateValidY() {
        Coordinate coord = new Coordinate(1, 1);
        assertEquals(1, coord.getY(), "La coordinata Y dovrebbe essere 1");
    }

    @Test
    void testCoordinateInvalid() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Coordinate(CORDILLEGAL, CORDILLEGAL);
        }, "Dovrebbe lanciare un'eccezione per coordinate illegali");
    }

    @Test
    void testCoordinateFromStringValidX() {
        Coordinate coord = new Coordinate("a1");
        assertEquals(0, coord.getX(), "La coordinata X dovrebbe essere 0");
    }

    @Test
    void testCoordinateFromStringValidY() {
        Coordinate coord = new Coordinate("a1");
        assertEquals(0, coord.getY(), "La coordinata Y dovrebbe essere 0");
    }

    @Test
    void testCoordinateFromStringInvalid() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Coordinate("z9");
        }, "Dovrebbe lanciare un'eccezione per coordinate non valide");
    }

    @Test
    void testCalcolaDistanza() {
        Coordinate c1 = new Coordinate(0, 0);
        Coordinate c2 = new Coordinate(CORDX, CORDY_2);
        assertEquals(RESULT, Coordinate.calcolaDistanza(c1, c2), "La distanza calcolata dovrebbe essere 5.0");
    }

    @Test
    void testIsBloccabileFalse1() {
        Coordinate c1 = new Coordinate(0, 0);
        assertFalse(Coordinate.isBloccabile(c1), "Coordinate (0, 0) non dovrebbero essere bloccabili");
    }

    @Test
    void testIsBloccabileFalse2() {
        Coordinate c2 = new Coordinate(1, 1);
        assertFalse(Coordinate.isBloccabile(c2), "Coordinate (1, 1) non dovrebbero essere bloccabili");
    }

    @Test
    void testHashCodeEqual() {
        Coordinate c1 = new Coordinate(2, 2);
        Coordinate c2 = new Coordinate(2, 2);
        assertEquals(c1.hashCode(), c2.hashCode(), "I codici hash di c1 e c2 dovrebbero essere uguali");
    }

    @Test
    void testHashCodeNotEqual() {
        Coordinate c1 = new Coordinate(2, 2);
        Coordinate c3 = new Coordinate(CORDY_3, CORDX_3);
        assertNotEquals(c1.hashCode(), c3.hashCode(), "I codici hash di c1 e c3 non dovrebbero essere uguali");
    }

    @Test
    void testNotEqualsWithDifferentObject() {
        Coordinate c1 = new Coordinate(2, 2);
        Object differentObject = new Object(); // Un oggetto diverso da Coordinate
        assertFalse(c1.equals(differentObject),
        "Coordinate c1 non dovrebbero essere uguali a un oggetto di tipo diverso");
    }

    @Test
    void testEqualsWithSameObject() {
        Coordinate c1 = new Coordinate(2, 2);
        assertTrue(c1.equals(c1), "Coordinate c1 dovrebbero essere uguali a se stesse");
    }
    @Test
    void testEqualsWithNull() {
        Coordinate c1 = new Coordinate(2, 2);
        assertNotNull(c1, "L'oggetto Coordinate non dovrebbe essere null");
    }
}
