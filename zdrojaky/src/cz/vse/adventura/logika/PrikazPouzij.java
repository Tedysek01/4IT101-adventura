package cz.vse.adventura.logika;

/**
 * Třída implementující příkaz "pouzij".
 * Příkaz umožňuje použít předmět z batohu. Klíčová interakce:
 * použití klíčů u bytu = výhra hry.
 *
 * @author Tadeáš
 * @version LS 2025/2026
 */
class PrikazPouzij implements IPrikaz {

    private static final String NAZEV = "pouzij";
    private Hra hra;

    /**
     * Konstruktor příkazu.
     *
     * @param hra odkaz na hru (pro přístup k hernímu plánu a ukončení hry)
     */
    public PrikazPouzij(Hra hra) {
        this.hra = hra;
    }

    /**
     * Provádí příkaz "pouzij". Zkontroluje, zda hráč má daný předmět
     * v batohu, a provede příslušnou akci:
     * - klíče u bytu → výhra
     * - powerbank → informace o nabití telefonu
     * - sluchátka → flavor text
     * - voda → spotřebuje se
     * - ostatní → nelze použít
     *
     * @param parametry název předmětu k použití
     * @return zpráva pro hráče
     */
    @Override
    public String provedPrikaz(String... parametry) {
        if (parametry.length == 0) {
            return "Co mám použít? Musíš zadat název předmětu.";
        }

        String nazevVeci = parametry[0];
        HerniPlan plan = hra.getHerniPlan();

        if (!plan.getBatoh().obsahuje(nazevVeci)) {
            return "Nemáš '" + nazevVeci + "' v batohu.";
        }

        // Klíče u bytu = výhra
        if (nazevVeci.equals("klice") && plan.getAktualniProstor().getNazev().equals("byt")) {
            hra.setVyhra(true);
            hra.setKonecHry(true);
            return "Otáčíš klíčem v zámku. Cvak. Dveře se otevřou.\n"
                 + "Padáš na postel, ani si nesundáš boty.\n"
                 + "Žižkov v noci poražen. Vyhrál jsi.";
        }

        // Klíče jinde než u bytu
        if (nazevVeci.equals("klice")) {
            return "Tady klíče nepotřebuješ. Potřebuješ je u svého bytu.";
        }

        // Powerbank - jen informativní, funguje pasivně pro temnou uličku
        if (nazevVeci.equals("powerbank")) {
            return "Powerbanka nabíjí tvůj telefon. Displej se rozsvítí. Teď aspoň uvidíš ve tmě.";
        }

        // Sluchátka - flavor text
        if (nazevVeci.equals("sluchatka")) {
            return "Nasadíš si sluchátka. Svět je najednou tišší a příjemnější. Žádný small talk.";
        }

        // Voda - využití dědičnosti přes KonzumovatelnaVec (DOMÁCÍ ÚKOL TÝDEN 12).
        // Místo prostého odebrání zkontrolujeme, že je voda opravdu konzumovatelná,
        // označíme ji jako spotřebovanou a teprve potom ji odebereme z batohu.
        if (nazevVeci.equals("voda")) {
            Vec vec = plan.getBatoh().getVec("voda");
            if (vec instanceof KonzumovatelnaVec) {
                KonzumovatelnaVec konzum = (KonzumovatelnaVec) vec;
                konzum.spotrebuj();
            }
            plan.getBatoh().odeber("voda");
            return "Vypiješ vodu jedním douškem. Trochu to pomáhá.";
        }

        return "Nevíš, jak bys '" + nazevVeci + "' použil.";
    }

    /**
     * Vrací název příkazu.
     *
     * @return název příkazu "pouzij"
     */
    @Override
    public String getNazev() {
        return NAZEV;
    }
}
