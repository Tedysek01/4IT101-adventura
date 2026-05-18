package cz.vse.adventura.logika;

/**
 * Konfigurace hry - drží globální nastavení (kapacita batohu, název hry, verze).
 * Implementuje návrhový vzor Singleton: v celé aplikaci existuje pouze
 * jedna instance, kterou získáme přes Konfigurace.getInstance().
 *
 * === DOMÁCÍ ÚKOL TÝDEN 12: Návrhový vzor Singleton ===
 *
 * @author Tadeáš
 * @version LS 2025/2026
 */
public class Konfigurace {

    private static Konfigurace instance;

    private final int maxKapacitaBatohu;
    private final String nazevHry;
    private final String verze;

    /**
     * Soukromý konstruktor - aby nikdo zvenčí nemohl vytvořit
     * další instanci. To je podstata Singletonu.
     */
    private Konfigurace() {
        this.maxKapacitaBatohu = 4;
        this.nazevHry = "Noc na Žižkově";
        this.verze = "1.0";
    }

    /**
     * Vrací jedinou instanci konfigurace. Když ještě neexistuje,
     * vytvoří se. (Tzv. "lazy initialization".)
     *
     * @return jediná instance Konfigurace
     */
    public static Konfigurace getInstance() {
        if (instance == null) {
            instance = new Konfigurace();
        }
        return instance;
    }

    /**
     * @return maximální počet věcí, které lze mít v batohu
     */
    public int getMaxKapacitaBatohu() {
        return maxKapacitaBatohu;
    }

    /**
     * @return název hry
     */
    public String getNazevHry() {
        return nazevHry;
    }

    /**
     * @return verze hry
     */
    public String getVerze() {
        return verze;
    }
}
