package cz.vse.adventura.logika;

/**
 * Průvodce - speciální postava, která navíc hráči dá radu.
 * Dědí ze třídy Postava a přidává atribut "rada" s metodou daRadu().
 *
 * === DOMÁCÍ ÚKOL TÝDEN 12: Dědičnost (Pruvodce extends Postava) ===
 *
 * @author Tadeáš
 * @version LS 2025/2026
 */
public class Pruvodce extends Postava {

    private String rada;

    /**
     * Vytvoří průvodce s textem proslovu a textem rady.
     *
     * @param jmeno   jméno postavy
     * @param proslov proslov, který postava řekne při interakci
     * @param rada    text rady, který průvodce dá hráči navíc
     */
    public Pruvodce(String jmeno, String proslov, String rada) {
        super(jmeno, proslov);
        this.rada = rada;
    }

    /**
     * Vrací radu, kterou průvodce hráči dává.
     *
     * @return text rady
     */
    public String daRadu() {
        return rada;
    }
}
