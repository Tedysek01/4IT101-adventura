package cz.vse.adventura.logika;

/**
 * Třída představující postavu (NPC) ve hře.
 * Každá postava má jméno a proslov, který řekne při interakci s hráčem.
 * Postavy se nacházejí v prostorech a hráč s nimi může mluvit příkazem "promluv".
 *
 * @author Tadeáš
 * @version LS 2025/2026
 */
public class Postava {

    private String jmeno;
    private String proslov;

    /**
     * Vytvoří novou postavu se zadanými parametry.
     *
     * @param jmeno   jednoznačné jméno postavy (bez mezer)
     * @param proslov text, který postava říká při interakci
     */
    public Postava(String jmeno, String proslov) {
        this.jmeno = jmeno;
        this.proslov = proslov;
    }

    /**
     * Vrací jméno postavy.
     *
     * @return jméno postavy
     */
    public String getJmeno() {
        return jmeno;
    }

    /**
     * Vrací proslov postavy.
     *
     * @return text proslovu
     */
    public String getProslov() {
        return proslov;
    }

    /**
     * Nastaví nový proslov postavy (např. po interakci se změní dialog).
     *
     * @param proslov nový text proslovu
     */
    public void setProslov(String proslov) {
        this.proslov = proslov;
    }
}
