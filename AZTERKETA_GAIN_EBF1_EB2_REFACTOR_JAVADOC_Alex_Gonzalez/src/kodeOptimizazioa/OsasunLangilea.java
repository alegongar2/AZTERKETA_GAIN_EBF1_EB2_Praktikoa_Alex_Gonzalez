package kodeOptimizazioa;

import java.time.LocalDate;
import java.time.Period;

public class OsasunLangilea {
	
	 protected String izena;
	 protected String abizena;
	 LocalDate jaiotzeData;
	 private String telefonoa;
	 private String helbidea;

	public OsasunLangilea() {
		super();
	}

	public void pazienteaBisitatu() {
	    System.out.println("Pazientea bisitatzen...");
	}

	public String izenOsoaLortu() {
	    return izena + " " + abizena;
	}

	public int adinaKalkulatu() {
	    return Period.between(jaiotzeData, LocalDate.now()).getYears();
	}

}