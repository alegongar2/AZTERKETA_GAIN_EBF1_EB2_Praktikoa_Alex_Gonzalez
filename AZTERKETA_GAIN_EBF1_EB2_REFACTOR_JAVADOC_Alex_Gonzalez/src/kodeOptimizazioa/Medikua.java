package kodeOptimizazioa;

import java.time.LocalDate;

public class Medikua extends OsasunLangilea {

    
    private int medikuErregistroZenbakia;

    public void diagnostikoaEgin() {
        System.out.println("Diagnostikoa egiten...");
    }

    public void altaEgiaztatu() {
        System.out.println("Alta egiaztatzen...");
    }

    public boolean altaSinatuDezake(int esperientzia) {
            return esperientzia>=5;
    }
}