package cz.vse.adventura.logika;

/**
 * Třída PrikazJdi implementuje příkaz "jdi" pro přechod mezi prostory.
 *
 * Obsahuje speciální kontroly pro pohyb po Žižkově:
 * - do temné uličky potřebuješ powerbank (nabitý telefon)
 * - na Parukářku tě nepustí opilec, dokud mu nedáš kebab
 * - z Parukářky do nočních potravin musíš nejdřív odmítnout kamaráda
 *
 * @author Tadeáš
 * @version LS 2025/2026
 */
class PrikazJdi implements IPrikaz {

    private static final String NAZEV = "jdi";
    private HerniPlan plan;

    /**
     * Konstruktor příkazu.
     *
     * @param plan herní plán, ve kterém se bude "chodit"
     */
    public PrikazJdi(HerniPlan plan) {
        this.plan = plan;
    }

    /**
     * Provádí příkaz "jdi". Zkouší přejít do zadaného prostoru.
     * Před přechodem kontroluje speciální podmínky (powerbank, opilec, kamarád).
     *
     * @param parametry název cílového prostoru
     * @return zpráva pro hráče (popis nového prostoru nebo chybová hláška)
     */
    @Override
    public String provedPrikaz(String... parametry) {
        if (parametry.length == 0) {
            return "Kam mám jít? Musíš zadat jméno východu.";
        }

        String smer = parametry[0];
        Prostor sousedniProstor = plan.getAktualniProstor().vratSousedniProstor(smer);

        if (sousedniProstor == null) {
            return "Tam se odsud jít nedá!";
        }

        // Kontrola: do temné uličky potřebuješ powerbank
        if (sousedniProstor.getNazev().equals("temna_ulicka")
                && !plan.getBatoh().obsahuje("powerbank")) {
            return "Je tam absolutní tma. Telefon je mrtvej a bez světla tam nemůžeš.\n"
                 + "Potřebuješ něco, čím nabít telefon.";
        }

        // Kontrola: opilec blokuje cestu z okraje Vítkova na Parukářku
        if (sousedniProstor.getNazev().equals("parukarka")
                && plan.getAktualniProstor().getNazev().equals("okraj_vitkova")
                && !plan.isOpilecPusten()) {
            return "Opilec ti blokuje cestu. Huhlá něco o cigáru a nechce tě pustit.\n"
                 + "Možná by ho šlo uplatit něčím k jídlu...";
        }

        // Kontrola: kamarád blokuje cestu z Parukářky do nočních potravin
        if (sousedniProstor.getNazev().equals("nocni_potraviny")
                && plan.getAktualniProstor().getNazev().equals("parukarka")
                && !plan.isKamaradOdmitnut()) {
            return "Kamarád ti stojí v cestě a táhne tě dovnitř.\n"
                 + "Musíš ho nejdřív odmítnout (příkaz 'odmitni').";
        }

        plan.setAktualniProstor(sousedniProstor);
        return sousedniProstor.dlouhyPopis();
    }

    /**
     * Vrací název příkazu.
     *
     * @return název příkazu "jdi"
     */
    @Override
    public String getNazev() {
        return NAZEV;
    }
}
