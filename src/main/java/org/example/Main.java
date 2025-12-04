package org.example;
import java.util.Scanner;

public class Main {

    public static String szyfr(String tekst, int klucz) {
        String wynik = "";
        klucz = klucz % 26;

        for (char znak : tekst.toCharArray()) {

            if (znak == ' ') {
                wynik += " ";
            } else {
                int pozycja = znak - 'a';
                int nowaPozycja = (pozycja + klucz) % 26;
                if (nowaPozycja < 0) nowaPozycja += 26;
                wynik += (char) ('a' + nowaPozycja);
            }
        }

        return wynik;
    }


}
