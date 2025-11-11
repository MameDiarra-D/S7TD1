package org.fiche1;

import java.time.LocalDate;

public class TestEXO1CH1 {
    public static void main(String[] args) {
        ExoaplliCH1 e = new ExoaplliCH1(
                "EMP001",
                "Diallo",
                LocalDate.of(1998, 5, 10),
                LocalDate.of(2020, 1, 15)
        );
        System.out.println(e);
        System.out.println("Âge : " + e.getAge());
        System.out.println("Ancienneté : " + e.getAnciennete());
        System.out.println(e);

    }
}
