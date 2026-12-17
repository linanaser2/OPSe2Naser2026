package business;

import static org.junit.jupiter.api.Assertions.*;

import java.util.function.BooleanSupplier;

import org.junit.jupiter.api.Test;

class test {

	 @Test
	    void test() {

	        Auto auto = new Auto(
	            "E-AS-123",
	            "Opel",
	            "Mokka",
	            65f,
	            new String[] {
	            		"13.12.2026-16.12.2026 "
	            		 ," 18.12.2026-23.12.2026"
	            });

	        BooleanSupplier bs =
	            () -> auto.getKennzeichen().equals("E-AS-123");

	        assertTrue(bs, "Fehler!");
	    }

	    @Test
	    void testExc() {

	        Throwable exc = assertThrows(
	            IllegalArgumentException.class, () -> {

	                new Auto(
	                    "E-AS-123",
	                    "Opel",
	                    "Mokka",
	                    65f,
	                    null);
	            });
	    }
	}



/*
 * TeestFall: 
 * E-AS-123
 *  Opel
 *   Mokka
 *   64
 * 13.12.2026-16.12.2026 
 * 18.12.2026-23.12.2026
 */
