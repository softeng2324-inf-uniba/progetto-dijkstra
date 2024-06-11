package it.uniba.app.Entity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import it.uniba.application_package.Entity.Coordinate;

class CoordinateTest {
    public static final int CORDX = 3;
    public static final int CORDY = 5;
    public static final int CORDY_2 = 4;
    public static final int CORDXSBAGLIATA = -1;
    public static final int CORDYSBAGLIATA = 8;
    public static final int CORDILLEGAL = 10;
    public static final Double RESULT = 5.0;

    @Test
    public void testCoordinateCostruttoreValide() {
        int coordXAtteso = CORDX;
        int coordYAtteso = CORDY;

        Coordinate coordinate = new Coordinate(coordYAtteso, coordXAtteso);

        // Verifica che le coordinate siano state inizializzate correttamente
        assertEquals(coordXAtteso, coordinate.getX(), "La coordinata X dovrebbe essere 3");
        assertEquals(coordYAtteso, coordinate.getY(), "La coordinata Y dovrebbe essere 5");
    }

    @Test
    public void testCoordinateCostruttoreInvalide() {
        int coordXInvalido = CORDXSBAGLIATA;
        int coordYInvalido = CORDYSBAGLIATA;

        // Verifica che venga lanciata un'eccezione IllegalArgumentException per coordX invalido
        Exception exceptionX = assertThrows(IllegalArgumentException.class, () -> {
            new Coordinate(0, coordXInvalido);
        });
        assertEquals("Coordinate fuori dai limiti",
        exceptionX.getMessage(), "Il messaggio dell'eccezione dovrebbe essere 'Coordinate fuori dai limiti'");
        // Verifica che venga lanciata un'eccezione IllegalArgumentException per coordY invalido
        Exception exceptionY = assertThrows(IllegalArgumentException.class, () -> {
            new Coordinate(coordYInvalido, 0);
        });
        assertEquals("Coordinate fuori dai limiti",
        exceptionY.getMessage(), "Il messaggio dell'eccezione dovrebbe essere 'Coordinate fuori dai limiti'");
    }

    @Test
    void testCoordinateValid() {
        Coordinate coord = new Coordinate(1, 1);
        assertEquals(1, coord.getX());
        assertEquals(1, coord.getY());
    }

    @Test
    void testCoordinateInvalid() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Coordinate(CORDILLEGAL, CORDILLEGAL);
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
        Coordinate c2 = new Coordinate(CORDX, CORDY_2);
        assertEquals(RESULT, Coordinate.calcolaDistanza(c1, c2));
    }
}
