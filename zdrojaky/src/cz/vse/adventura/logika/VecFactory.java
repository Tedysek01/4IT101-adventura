package cz.vse.adventura.logika;

/**
 * Tovární třída pro vytváření instancí věcí ve hře.
 * Implementuje návrhový vzor Factory: místo abychom v HerniPlanu psali
 * stále dokola "new Vec(...)" s dlouhými parametry, voláme krátkou
 * metodu VecFactory.vytvorKlice() a popis je na jednom místě.
 *
 * === DOMÁCÍ ÚKOL TÝDEN 12: Návrhový vzor Factory ===
 *
 * @author Tadeáš
 * @version LS 2025/2026
 */
public class VecFactory {

    /**
     * Vytvoří klíče od bytu (výherní předmět).
     *
     * @return nová instance Vec představující klíče
     */
    public static Vec vytvorKlice() {
        return new Vec("klice",
            "Klíče od bytu. Bez nich se domů nedostaneš.",
            true);
    }

    /**
     * Vytvoří powerbank pro nabití telefonu.
     *
     * @return nová instance Vec představující powerbank
     */
    public static Vec vytvorPowerbank() {
        return new Vec("powerbank",
            "Powerbanka. Někdo ji tu zapomněl. Nabije ti telefon.",
            true);
    }

    /**
     * Vytvoří sluchátka (flavor předmět).
     *
     * @return nová instance Vec představující sluchátka
     */
    public static Vec vytvorSluchatka() {
        return new Vec("sluchatka",
            "Sluchátka. Ochrana před sociálními interakcemi.",
            true);
    }

    /**
     * Vytvoří lahev vody jako konzumovatelnou věc.
     *
     * @return nová instance KonzumovatelnaVec představující vodu
     */
    public static KonzumovatelnaVec vytvorVodu() {
        return new KonzumovatelnaVec("voda",
            "Láhev vody. Na osvěžení po dlouhé cestě.");
    }

    /**
     * Vytvoří kebab (jídlo na uplacení opilce).
     *
     * @return nová instance Vec představující kebab
     */
    public static Vec vytvorKebab() {
        return new Vec("kebab",
            "Kebab. Teplej, mastnej, dokonalej.",
            true);
    }

    /**
     * Vytvoří barový stůl (nepřenositelný).
     *
     * @return nová instance Vec představující barový stůl
     */
    public static Vec vytvorBarovyStul() {
        return new Vec("barovy_stul",
            "Těžkej dubovej stůl plnej sklenic. Ten fakt neuneseš.",
            false);
    }

    /**
     * Vytvoří automat na jízdenky (nepřenositelný).
     *
     * @return nová instance Vec představující automat na jízdenky
     */
    public static Vec vytvorAutomatNaJizdenky() {
        return new Vec("automat_na_jizdenky",
            "Automat na jízdenky. Stejně nikam nejedeš.",
            false);
    }
}
