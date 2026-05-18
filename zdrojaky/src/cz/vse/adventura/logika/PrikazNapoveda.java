package cz.vse.adventura.logika;

/**
 * Třída PrikazNapoveda implementuje příkaz "napoveda".
 * Zobrazí hráči nápovědu s cílem hry a seznam dostupných příkazů.
 *
 * @author Tadeáš
 * @version LS 2025/2026
 */
class PrikazNapoveda implements IPrikaz {

    private static final String NAZEV = "napoveda";
    private SeznamPrikazu platnePrikazy;

    /**
     * Konstruktor příkazu.
     *
     * @param platnePrikazy seznam příkazů, které nápověda zobrazí
     */
    public PrikazNapoveda(SeznamPrikazu platnePrikazy) {
        this.platnePrikazy = platnePrikazy;
    }

    /**
     * Vrací nápovědu ke hře - cíl, tipy a seznam příkazů.
     *
     * @param parametry příkaz nemá parametry
     * @return text nápovědy
     */
    @Override
    public String provedPrikaz(String... parametry) {
        return "=== NÁPOVĚDA ===\n\n"
             + "Cíl: Dostat se z baru U Vystřelenýho Oka domů na Žižkově.\n"
             + "Najdi cestu, posbírej co potřebuješ a u dveří bytu použij klíče.\n\n"
             + "Příkazy:\n"
             + "  jdi <místo>      - přejdi do sousedního prostoru\n"
             + "  seber <věc>      - seber předmět z prostoru do batohu\n"
             + "  poloz <věc>      - vyndá věc z batohu do prostoru\n"
             + "  inventar         - vypíše obsah batohu\n"
             + "  vypis prostor    - znovu vypíše popis místa\n"
             + "  vypis batoh      - obsah batohu i s kapacitou\n"
             + "  promluv <osoba>  - oslov postavu v prostoru\n"
             + "  pouzij <věc>     - použij věc z batohu (např. klíče u bytu)\n"
             + "  odmitni          - odmítni něčí nabídku\n"
             + "  napoveda         - zobrazí tuto nápovědu\n"
             + "  konec            - ukončí hru\n\n"
             + "Tipy:\n"
             + "- Mluv s lidmi. Někteří pomůžou, někteří jsou past.\n"
             + "- Sbírej věci. Většinu budeš potřebovat dál.\n"
             + "- Funguje i 'help', 'mluv', 'vezmi', 'i' - zkus co tě napadne.";
    }

    /**
     * Vrací název příkazu.
     *
     * @return název příkazu "napoveda"
     */
    @Override
    public String getNazev() {
        return NAZEV;
    }
}
