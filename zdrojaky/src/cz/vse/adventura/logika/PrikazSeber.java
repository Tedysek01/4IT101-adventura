package cz.vse.adventura.logika;

/**
 * Třída implementující příkaz "seber".
 * Příkaz sebere přenositelnou věc z aktuálního prostoru a vloží ji do batohu.
 * Batoh má omezenou kapacitu (max 4 věci).
 *
 * @author Tadeáš
 * @version LS 2025/2026
 */
class PrikazSeber implements IPrikaz {

    private static final String NAZEV = "seber";
    private HerniPlan plan;

    /**
     * Konstruktor příkazu.
     *
     * @param plan herní plán s přístupem k prostorům a batohu
     */
    public PrikazSeber(HerniPlan plan) {
        this.plan = plan;
    }

    /**
     * Provádí příkaz "seber". Pokusí se vzít zadanou věc z aktuálního
     * prostoru a vložit ji do batohu. Kontroluje, zda věc existuje,
     * je přenositelná a zda je v batohu místo.
     *
     * @param parametry název věci k sebrání
     * @return zpráva pro hráče
     */
    @Override
    public String provedPrikaz(String... parametry) {
        if (parametry.length == 0) {
            return "Co mám sebrat? Musíš zadat název věci.";
        }

        String nazevVeci = parametry[0];
        Prostor aktualniProstor = plan.getAktualniProstor();

        if (!aktualniProstor.obsahujeVec(nazevVeci)) {
            return "Věc '" + nazevVeci + "' tu není.";
        }

        Vec vec = aktualniProstor.getVec(nazevVeci);

        if (!vec.jePrenositelna()) {
            return "Tohle fakt neuneseš. " + vec.getPopis();
        }

        if (plan.getBatoh().jePlny()) {
            return "Batoh je plný. Nejdřív něco polož.";
        }

        aktualniProstor.odeberVec(nazevVeci);
        plan.getBatoh().vloz(vec);
        return "Sebral jsi: " + nazevVeci + ".";
    }

    /**
     * Vrací název příkazu.
     *
     * @return název příkazu "seber"
     */
    @Override
    public String getNazev() {
        return NAZEV;
    }
}
