package cz.vse.adventura.logika;

/**
 * Konzumovatelná věc - speciální druh věci, kterou lze spotřebovat.
 * Dědí ze třídy Vec a přidává příznak, že je věc spotřebovaná.
 * Příklad použití: voda - po vypití se označí jako spotřebovaná
 * a zmizí z batohu.
 *
 * === DOMÁCÍ ÚKOL TÝDEN 12: Dědičnost (KonzumovatelnaVec extends Vec) ===
 *
 * @author Tadeáš
 * @version LS 2025/2026
 */
public class KonzumovatelnaVec extends Vec {

    private boolean spotrebovana;

    /**
     * Vytvoří novou konzumovatelnou věc. Vždy přenositelná
     * (jinak by nešla spotřebovat).
     *
     * @param nazev název věci
     * @param popis popis věci
     */
    public KonzumovatelnaVec(String nazev, String popis) {
        super(nazev, popis, true);
        this.spotrebovana = false;
    }

    /**
     * Označí věc za spotřebovanou.
     */
    public void spotrebuj() {
        this.spotrebovana = true;
    }

    /**
     * Vrací, zda už byla věc spotřebovaná.
     *
     * @return true pokud byla věc spotřebovaná
     */
    public boolean jeSpotrebovana() {
        return spotrebovana;
    }
}
