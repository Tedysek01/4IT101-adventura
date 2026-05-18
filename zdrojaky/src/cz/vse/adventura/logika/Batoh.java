package cz.vse.adventura.logika;

import java.util.HashMap;
import java.util.Map;

/**
 * Třída představující batoh (inventář) hráče.
 * Batoh má omezenou kapacitu (počet věcí načte z Konfigurace).
 * Hráč do něj může vkládat přenositelné věci a zase je vyndávat.
 *
 * @author Tadeáš
 * @version LS 2025/2026
 */
public class Batoh {

    private final int maxKapacita;
    private Map<String, Vec> obsah;

    /**
     * Vytvoří prázdný batoh. Maximální kapacita se načte z Konfigurace
     * (návrhový vzor Singleton - DOMÁCÍ ÚKOL TÝDEN 12).
     */
    public Batoh() {
        this.maxKapacita = Konfigurace.getInstance().getMaxKapacitaBatohu();
        obsah = new HashMap<>();
    }

    /**
     * Vloží předmět do batohu, pokud v něm je místo.
     *
     * @param vec předmět k vložení
     * @return true pokud se předmět podařilo vložit, false pokud je batoh plný
     */
    public boolean vloz(Vec vec) {
        if (obsah.size() >= maxKapacita) {
            return false;
        }
        obsah.put(vec.getNazev(), vec);
        return true;
    }

    /**
     * Odebere předmět z batohu podle názvu.
     *
     * @param nazev název předmětu k odebrání
     * @return odebraný předmět, nebo null pokud předmět v batohu není
     */
    public Vec odeber(String nazev) {
        return obsah.remove(nazev);
    }

    /**
     * Zjistí, zda batoh obsahuje předmět daného názvu.
     *
     * @param nazev název hledaného předmětu
     * @return true pokud batoh předmět obsahuje
     */
    public boolean obsahuje(String nazev) {
        return obsah.containsKey(nazev);
    }

    /**
     * Vrátí věc z batohu podle názvu (bez odebrání).
     *
     * @param nazev název hledané věci
     * @return věc, nebo null pokud v batohu není
     */
    public Vec getVec(String nazev) {
        return obsah.get(nazev);
    }

    /**
     * Vrací textový výpis obsahu batohu.
     *
     * @return seznam předmětů v batohu, nebo informaci že je prázdný
     */
    public String vypisObsah() {
        if (obsah.isEmpty()) {
            return "Batoh je prázdný.";
        }
        return "V batohu máš: " + String.join(", ", obsah.keySet());
    }

    /**
     * Zjistí, zda je batoh plný (obsahuje maximální počet předmětů).
     *
     * @return true pokud batoh dosáhl maximální kapacity
     */
    public boolean jePlny() {
        return obsah.size() >= maxKapacita;
    }

    /**
     * Vrací aktuální počet předmětů v batohu.
     *
     * @return počet předmětů v batohu
     */
    public int getPocet() {
        return obsah.size();
    }
}
