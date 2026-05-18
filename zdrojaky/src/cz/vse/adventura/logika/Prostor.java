package cz.vse.adventura.logika;

import java.util.Collection;
import java.util.Collections;
import java.util.Set;
import java.util.HashSet;
import java.util.Map;
import java.util.HashMap;

/**
 * Třída Prostor popisuje jednotlivé prostory (místnosti) hry.
 *
 * "Prostor" reprezentuje jedno místo ve scénáři hry.
 * Prostor může mít sousední prostory připojené přes východy,
 * může obsahovat věci (předměty) a postavy (NPC).
 *
 * @author Michael Kolling, Lubos Pavlicek, Jarmila Pavlickova, Tadeáš
 * @version LS 2025/2026
 */
public class Prostor {

    private String nazev;
    private String popis;
    private Set<Prostor> vychody;
    private Map<String, Vec> veci;
    private Map<String, Postava> postavy;

    /**
     * Vytvoření prostoru se zadaným názvem a popisem.
     *
     * @param nazev nazev prostoru, jednoznačný identifikátor bez mezer
     * @param popis popis prostoru zobrazený hráči
     */
    public Prostor(String nazev, String popis) {
        this.nazev = nazev;
        this.popis = popis;
        vychody = new HashSet<>();
        veci = new HashMap<>();
        postavy = new HashMap<>();
    }

    /**
     * Definuje východ z prostoru (sousední prostor).
     * Druhé zadání stejného prostoru tiše přepíše předchozí.
     *
     * @param vedlejsi prostor, který sousedí s aktuálním prostorem
     */
    public void setVychod(Prostor vedlejsi) {
        vychody.add(vedlejsi);
    }

    /**
     * Porovnání dvou prostorů podle názvu.
     *
     * @param o objekt k porovnání
     * @return true pokud mají stejný název
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Prostor)) {
            return false;
        }
        Prostor druhy = (Prostor) o;
        return (java.util.Objects.equals(this.nazev, druhy.nazev));
    }

    /**
     * Vrací hash kód prostoru na základě názvu.
     *
     * @return hash kód
     */
    @Override
    public int hashCode() {
        int vysledek = 3;
        int hashNazvu = java.util.Objects.hashCode(this.nazev);
        vysledek = 37 * vysledek + hashNazvu;
        return vysledek;
    }

    /**
     * Vrací název prostoru.
     *
     * @return název prostoru
     */
    public String getNazev() {
        return nazev;
    }

    /**
     * Vrací dlouhý popis prostoru včetně východů, věcí a postav.
     *
     * @return kompletní popis prostoru
     */
    public String dlouhyPopis() {
        String text = popis + "\n" + popisVychodu();
        if (!veci.isEmpty()) {
            text += "\n" + popisVeci();
        }
        if (!postavy.isEmpty()) {
            text += "\n" + popisPostav();
        }
        return text;
    }

    /**
     * Vrací textový řetězec popisující východy z prostoru.
     *
     * @return popis východů
     */
    private String popisVychodu() {
        String text = "Východy:";
        boolean prvni = true;
        for (Prostor sousedni : vychody) {
            text += (prvni ? " " : ", ") + sousedni.getNazev();
            prvni = false;
        }
        return text;
    }

    /**
     * Vrací textový řetězec se seznamem věcí v prostoru.
     *
     * @return popis věcí v prostoru
     */
    private String popisVeci() {
        String text = "Vidíš:";
        boolean prvni = true;
        for (String nazevVeci : veci.keySet()) {
            text += (prvni ? " " : ", ") + nazevVeci;
            prvni = false;
        }
        return text;
    }

    /**
     * Vrací textový řetězec se seznamem postav v prostoru.
     *
     * @return popis postav v prostoru
     */
    private String popisPostav() {
        String text = "Postavy:";
        boolean prvni = true;
        for (String jmeno : postavy.keySet()) {
            text += (prvni ? " " : ", ") + jmeno;
            prvni = false;
        }
        return text;
    }

    /**
     * Vrací sousední prostor se zadaným názvem, nebo null.
     *
     * @param nazevSouseda název hledaného sousedního prostoru
     * @return sousední prostor, nebo null pokud neexistuje
     */
    public Prostor vratSousedniProstor(String nazevSouseda) {
        for (Prostor sousedni : vychody) {
            if (sousedni.getNazev().equals(nazevSouseda)) {
                return sousedni;
            }
        }
        return null;
    }

    /**
     * Vrací nemodifikovatelnou kolekci východů.
     *
     * @return kolekce sousedních prostorů
     */
    public Collection<Prostor> getVychody() {
        return Collections.unmodifiableCollection(vychody);
    }

    // ===== METODY PRO PRÁCI S VĚCMI =====

    /**
     * Vloží věc do prostoru.
     *
     * @param vec věc k vložení
     */
    public void vlozVec(Vec vec) {
        veci.put(vec.getNazev(), vec);
    }

    /**
     * Odebere věc z prostoru podle názvu.
     *
     * @param nazev název věci k odebrání
     * @return odebraná věc, nebo null pokud věc v prostoru není
     */
    public Vec odeberVec(String nazev) {
        return veci.remove(nazev);
    }

    /**
     * Zjistí, zda prostor obsahuje věc daného názvu.
     *
     * @param nazev název hledané věci
     * @return true pokud prostor věc obsahuje
     */
    public boolean obsahujeVec(String nazev) {
        return veci.containsKey(nazev);
    }

    /**
     * Vrátí věc z prostoru podle názvu (bez odebrání).
     *
     * @param nazev název hledané věci
     * @return věc, nebo null pokud v prostoru není
     */
    public Vec getVec(String nazev) {
        return veci.get(nazev);
    }

    // ===== METODY PRO PRÁCI S POSTAVAMI =====

    /**
     * Vloží postavu do prostoru.
     *
     * @param postava postava k vložení
     */
    public void vlozPostavu(Postava postava) {
        postavy.put(postava.getJmeno(), postava);
    }

    /**
     * Vrátí postavu z prostoru podle jména (bez odebrání).
     *
     * @param jmeno jméno hledané postavy
     * @return postava, nebo null pokud v prostoru není
     */
    public Postava getPostava(String jmeno) {
        return postavy.get(jmeno);
    }

    /**
     * Odebere postavu z prostoru podle jména.
     *
     * @param jmeno jméno postavy k odebrání
     * @return odebraná postava, nebo null
     */
    public Postava odeberPostavu(String jmeno) {
        return postavy.remove(jmeno);
    }
}
