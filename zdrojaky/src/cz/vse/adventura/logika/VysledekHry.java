package cz.vse.adventura.logika;

/**
 * Výčtový typ pro stav ukončení hry.
 * Nahrazuje dvojici boolean příznaků (vyhra, prohra) jediným
 * přehlednějším typem.
 *
 * === DOMÁCÍ ÚKOL TÝDEN 12: Návrhový vzor Enum ===
 *
 * @author Tadeáš
 * @version LS 2025/2026
 */
public enum VysledekHry {
    /** Hra ještě běží, není rozhodnuto. */
    HRAJE_SE,
    /** Hráč dorazil domů a použil klíče. */
    VYHRA,
    /** Hráč skončil v hospodě s kamarádem. */
    PROHRA,
    /** Hráč hru ukončil dobrovolně příkazem 'konec'. */
    UKONCENO
}
