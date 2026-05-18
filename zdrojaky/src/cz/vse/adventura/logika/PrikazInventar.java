package cz.vse.adventura.logika;

/**
 * Třída implementující příkaz "inventar".
 * Příkaz zobrazí obsah hráčova batohu.
 *
 * @author Tadeáš
 * @version LS 2025/2026
 */
class PrikazInventar implements IPrikaz {

    private static final String NAZEV = "inventar";
    private HerniPlan plan;

    /**
     * Konstruktor příkazu.
     *
     * @param plan herní plán s přístupem k batohu
     */
    public PrikazInventar(HerniPlan plan) {
        this.plan = plan;
    }

    /**
     * Provádí příkaz "inventar". Vypíše obsah batohu.
     *
     * @param parametry příkaz nemá parametry
     * @return textový výpis obsahu batohu
     */
    @Override
    public String provedPrikaz(String... parametry) {
        return plan.getBatoh().vypisObsah();
    }

    /**
     * Vrací název příkazu.
     *
     * @return název příkazu "inventar"
     */
    @Override
    public String getNazev() {
        return NAZEV;
    }
}
