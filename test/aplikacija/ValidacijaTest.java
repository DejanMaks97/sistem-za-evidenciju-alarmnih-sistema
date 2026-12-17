package aplikacija;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class ValidacijaTest {

	@Test
	void ispravniPodaci() {

	    boolean rezultat = Validacija.proveriPodatke(
	            "Marko Markovic",
	            "Novi Sad",
	            "Ugradnja alarmnog sistema"
	    );

	    assertTrue(rezultat);
	}
	@Test
	void prazanNazivKlijenta() {

	    boolean rezultat = Validacija.proveriPodatke(
	            "",
	            "Novi Sad",
	            "Ugradnja alarmnog sistema"
	    );

	    assertFalse(rezultat);
	}
	@Test
	void praznaAdresa() {

	    boolean rezultat = Validacija.proveriPodatke(
	            "Marko Markovic",
	            "",
	            "Ugradnja alarmnog sistema"
	    );

	    assertFalse(rezultat);
	}
	
	@Test
	void prazanOpisRadova() {

	    boolean rezultat = Validacija.proveriPodatke(
	            "Marko Markovic",
	            "Novi Sad",
	            ""
	    );

	    assertFalse(rezultat);
	}
	@Test
	void nazivSamoSaRazmacima() {

	    boolean rezultat = Validacija.proveriPodatke(
	            "   ",
	            "Novi Sad",
	            "Ugradnja alarmnog sistema"
	    );

	    assertFalse(rezultat);
	}

}
