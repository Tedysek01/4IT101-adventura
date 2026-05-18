package cz.vse.adventura.logika;

/**
 * Třída implementující příkaz "odmitni".
 * Speciální příkaz použitelný v hospodě Na Parukářce.
 * Hráč odmítne pozvání kamaráda jít dál do hospody,
 * čímž se vyhne game over pasti.
 *
 * @author Tadeáš
 * @version LS 2025/2026
 */
class PrikazOdmitni implements IPrikaz {

    private static final String NAZEV = "odmitni";
    private HerniPlan plan;

    /**
     * Konstruktor příkazu.
     *
     * @param plan herní plán s přístupem k hernímu stavu
     */
    public PrikazOdmitni(HerniPlan plan) {
        this.plan = plan;
    }

    /**
     * Provádí příkaz "odmitni". Funguje pouze v prostoru "parukarka",
     * kde hráč odmítne kamarádovo pozvání do hospody.
     * Nastaví příznak, že kamarád byl odmítnut, a hráč může pokračovat.
     *
     * @param parametry příkaz nemá parametry
     * @return zpráva pro hráče
     */
    @Override
    public String provedPrikaz(String... parametry) {
        if (!plan.getAktualniProstor().getNazev().equals("parukarka")) {
            return "Tady není co odmítat.";
        }

        if (plan.isKamaradOdmitnut()) {
            return "Už jsi kamaráda odmítl. Můžeš jít dál.";
        }

        plan.setKamaradOdmitnut(true);
        return "\"Ne dík, já fakt jdu domů.\"\n"
             + "Kamarád se tváří zklamaně: \"Ty jsi takovej nudnej...\"\n"
             + "Ale nechá tě jít. Konečně.";
    }

    /**
     * Vrací název příkazu.
     *
     * @return název příkazu "odmitni"
     */
    @Override
    public String getNazev() {
        return NAZEV;
    }
}
