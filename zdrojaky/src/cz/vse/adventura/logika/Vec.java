package cz.vse.adventura.logika;

/**
 * Třída představující předmět (věc) ve hře.
 * Předmět může být přenositelný (hráč si ho může vzít do batohu)
 * nebo nepřenositelný (zůstává v místnosti a nelze ho sebrat).
 *
 * @author Tadeáš
 * @version LS 2025/2026
 */
public class Vec {

    private String nazev;
    private String popis;
    private boolean prenositelna;

    /**
     * Vytvoří nový předmět se zadanými parametry.
     *
     * @param nazev         jednoznačný název předmětu (bez mezer)
     * @param popis         textový popis předmětu pro hráče
     * @param prenositelna  true pokud lze předmět vzít do batohu
     */
    public Vec(String nazev, String popis, boolean prenositelna) {
        this.nazev = nazev;
        this.popis = popis;
        this.prenositelna = prenositelna;
    }

    /**
     * Vrací název předmětu.
     *
     * @return název předmětu
     */
    public String getNazev() {
        return nazev;
    }

    /**
     * Vrací popis předmětu.
     *
     * @return textový popis předmětu
     */
    public String getPopis() {
        return popis;
    }

    /**
     * Zjistí, zda je předmět přenositelný.
     *
     * @return true pokud lze předmět vzít do batohu, false jinak
     */
    public boolean jePrenositelna() {
        return prenositelna;
    }
}
