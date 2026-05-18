package cz.vse.adventura.uiText;


import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

import cz.vse.adventura.logika.IHra;

/**
 *  Class TextoveRozhrani
 *
 *  Toto je uživatelského rozhraní aplikace Adventura.
 *  Tato třída vytváří instanci třídy Hra, která představuje logiku aplikace.
 *  Čte vstup zadaný uživatelem a předává tento řetězec logice a vypisuje odpověď logiky na konzoli.
 *  Umí hru hrát buď interaktivně (hraj()), nebo automaticky ze souboru (hrajZeSouboru()).
 *
 * @author     Michael Kolling, Lubos Pavlicek, Jarmila Pavlickova, Tadeáš
 * @version    LS 2025/2026
 */

public class TextoveRozhrani {
    private IHra hra;
    private Scanner scanner;

    /**
     *  Vytváří uživatelské rozhraní pro zadanou instanci hry.
     *
     * @param hra logická vrstva hry, kterou bude rozhraní ovládat
     */
    public TextoveRozhrani(IHra hra) {
        this.hra = hra;
        this.scanner = new Scanner(System.in);
    }

    /**
     *  Hlavní metoda hry. Vypíše úvodní text a pak opakuje čtení a zpracování
     *  příkazu od hráče do konce hry (dokud metoda konecHry() z logiky nevrátí
     *  hodnotu true). Nakonec vypíše text epilogu.
     */
    public void hraj() {
        System.out.println(hra.vratUvitani());

        // základní cyklus programu - opakovaně se čtou příkazy a poté
        // se provádějí do konce hry.

        while (!hra.konecHry()) {
            String radek = prectiString();
            String vystup = hra.zpracujPrikaz(radek);

            System.out.println();
            System.out.println(vystup);
            System.out.println();
        }

        System.out.println(hra.vratEpilog());
    }

    /**
     * Hraje hru automaticky podle příkazů ze souboru. Každý řádek je jeden příkaz.
     * Průběh se vypisuje na konzoli a zároveň se ukládá do souboru "vystup.txt".
     *
     * @param nazevSouboru cesta k textovému souboru s příkazy
     */
    public void hrajZeSouboru(String nazevSouboru) {
        try (
            BufferedReader cteni = new BufferedReader(new FileReader(nazevSouboru));
            PrintWriter zapis = new PrintWriter(new FileWriter("vystup.txt"))
        ) {
            System.out.println(hra.vratUvitani());
            zapis.println(hra.vratUvitani());

            // Dokud je v souboru další řádek a hra neskončila, prováděj cyklus.
            for (String radek = cteni.readLine();
                 radek != null && !hra.konecHry();
                 radek = cteni.readLine()) {

                System.out.println("> " + radek);
                zapis.println("> " + radek);

                String vystup = hra.zpracujPrikaz(radek);

                System.out.println();
                zapis.println();

                System.out.println(vystup);
                zapis.println(vystup);

                System.out.println();
                zapis.println();
            }

            System.out.println(hra.vratEpilog());
            zapis.println(hra.vratEpilog());

        } catch (FileNotFoundException e) {
            File file = new File(nazevSouboru);
            System.out.println("Soubor nebyl nalezen!\nProhledávaná cesta byla: "
                    + file.getAbsolutePath());
        } catch (IOException e) {
            System.out.println("Nelze hrát hru ze souboru, něco se pokazilo: "
                    + e.getMessage());
        }
    }

    /**
     *  Metoda přečte příkaz z příkazového řádku.
     *  Pokud vstup skončí (např. Ctrl+D nebo zavřený pipe), vrátí "konec"
     *  aby se hra slušně ukončila místo pádu.
     *
     *@return    Vrací přečtený příkaz jako instanci třídy String
     */
    private String prectiString() {
        System.out.print("> ");
        if (!scanner.hasNextLine()) {
            return "konec";
        }
        return scanner.nextLine();
    }

}
