package cz.vse.adventura.logika;

/**
 * Třída implementující příkaz "poloz".
 * Příkaz položí věc z batohu do aktuálního prostoru.
 *
 * @author Tadeáš
 * @version LS 2025/2026
 */
class PrikazPoloz implements IPrikaz {

    private static final String NAZEV = "poloz";
    private HerniPlan plan;

    /**
     * Konstruktor příkazu.
     *
     * @param plan herní plán s přístupem k prostorům a batohu
     */
    public PrikazPoloz(HerniPlan plan) {
        this.plan = plan;
    }

    /**
     * Provádí příkaz "poloz". Odebere věc z batohu a položí ji
     * do aktuálního prostoru.
     *
     * @param parametry název věci k položení
     * @return zpráva pro hráče
     */
    @Override
    public String provedPrikaz(String... parametry) {
        if (parametry.length == 0) {
            return "Co mám položit? Musíš zadat název věci.";
        }

        String nazevVeci = parametry[0];

        if (!plan.getBatoh().obsahuje(nazevVeci)) {
            return "Věc '" + nazevVeci + "' v batohu nemáš.";
        }

        Vec vec = plan.getBatoh().odeber(nazevVeci);
        plan.getAktualniProstor().vlozVec(vec);
        return "Položil jsi: " + nazevVeci + ".";
    }

    /**
     * Vrací název příkazu.
     *
     * @return název příkazu "poloz"
     */
    @Override
    public String getNazev() {
        return NAZEV;
    }
}
