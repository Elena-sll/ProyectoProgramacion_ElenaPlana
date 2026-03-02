package Programas;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class CuentaBancariaTest {

    @Test
    void testIngresarDinero() {
        Cuenta c = new Cuenta("ES0001", 100f);
        c.ingresarDinero(50f);
        assertEquals(150f, c.getSaldo(), 0.0001);
    }

    @Test
    void testExtraerDinero() {
        Cuenta c = new Cuenta("ES0002", 100f);
        c.extraerDinero(20f);
        assertEquals(80f, c.getSaldo(), 0.0001);
    }

    @Test
    void testIngresarNegativo() {
        Cuenta c = new Cuenta("ES0003", 100f);
        assertThrows(IllegalArgumentException.class, () -> {
            c.ingresarDinero(-10f);
        });
    }

    @Test
    void testExtraerMasDeSaldo() {
        Cuenta c = new Cuenta("ES0004", 50f);
        assertThrows(IllegalArgumentException.class, () -> {
            c.extraerDinero(100f);
        });
    }
}
