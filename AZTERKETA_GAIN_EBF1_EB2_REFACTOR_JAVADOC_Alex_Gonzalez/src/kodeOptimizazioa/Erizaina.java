package kodeOptimizazioa;

import java.time.LocalDate;
import java.time.Period;

public class Erizaina extends OsasunLangilea{

    private int erizainErregistroZenbakia;

    public void kurakEgin() {
        System.out.println("Kurak egiten...");
    }

    public void pazienteaBisitatu() {
        System.out.println("Pazientea bisitatzen...");
    }

    public void familiekinKontaktatu() {
        System.out.println("Familiarrekin kontaktatzen...");
    }

    public String izenOsoaLortu() {
        return izena + " " + abizena;
    }

    public int adinaKalkulatu() {
        return Period.between(jaiotzeData, LocalDate.now()).getYears();
    }

    public boolean medikazioaEmanDezake(int baimenMaila) {
            return baimenMaila>= 3;
        
    }
}