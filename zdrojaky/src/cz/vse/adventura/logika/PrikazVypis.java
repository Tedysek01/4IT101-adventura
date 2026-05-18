package cz.vse.adventura.logika;

/**
 * Třída implementující příkaz "vypis".
 * Podle parametru vypíše buď obsah aktuálního prostoru, nebo obsah batohu.
 *
 * @author Tadeáš
 * @version LS 2025/2026
 */
class PrikazVypis implements IPrikaz {

    private static final String NAZEV = "vypis";
    private HerniPlan plan;

    /**
     * Konstruktor příkazu.
     *
     * @param plan herní plán s přístupem k aktuálnímu prostoru a batohu
     */
    public PrikazVypis(HerniPlan plan) {
        this.plan = plan;
    }

    /**
     * Provádí příkaz "vypis". Podle parametru vrátí popis prostoru
     * nebo obsah batohu. Pro neznámý parametr vrátí nápovědu.
     *
     * @param parametry typ výpisu: "prostor" nebo "batoh"
     * @return textový výpis nebo chybová hláška
     */
    @Override
    public String provedPrikaz(String... parametry) {
        if (parametry.length == 0) {
            return "Co mám vypsat? Použij 'vypis prostor' nebo 'vypis batoh'.";
        }

        String typ = parametry[0];

        switch (typ) {
            case "prostor":
                return plan.getAktualniProstor().dlouhyPopis();
            case "batoh":
                return vypisBatoh();
            default:
                return "Nevím, co je '" + typ + "'. Použij 'vypis prostor' nebo 'vypis batoh'.";
        }
    }

    /**
     * Vypíše obsah batohu i s aktuální a maximální kapacitou.
     *
     * @return text s počtem věcí v batohu a jejich seznamem
     */
    private String vypisBatoh() {
        Batoh batoh = plan.getBatoh();
        int pocet = batoh.getPocet();
        return "Batoh (" + pocet + "/4): " + batoh.vypisObsah();
    }

    /**
     * Vrací název příkazu.
     *
     * @return název příkazu "vypis"
     */
    @Override
    public String getNazev() {
        return NAZEV;
    }
}
