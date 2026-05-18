package cz.vse.adventura.logika;

/**
 * Třída implementující příkaz "promluv".
 * Příkaz umožňuje mluvit s postavami v aktuálním prostoru.
 * Některé postavy mají speciální interakce - kebabář dá kebab,
 * opilec se nechá uplatit jídlem, kamarád je past (game over).
 *
 * @author Tadeáš
 * @version LS 2025/2026
 */
class PrikazPromluv implements IPrikaz {

    private static final String NAZEV = "promluv";
    private Hra hra;

    /**
     * Konstruktor příkazu.
     *
     * @param hra odkaz na hru (pro přístup k hernímu plánu a ukončení hry)
     */
    public PrikazPromluv(Hra hra) {
        this.hra = hra;
    }

    /**
     * Provádí příkaz "promluv". Najde postavu v aktuálním prostoru
     * a provede interakci. Speciální postavy mají unikátní chování:
     * - kebabář: dá hráči kebab (přidá ho do místnosti)
     * - opilec: když má hráč kebab, vezme si ho a uvolní cestu
     * - kamarád: vtáhne hráče do hospody → game over
     * - taxikář: jen flavor text
     *
     * @param parametry jméno postavy, se kterou chce hráč mluvit
     * @return zpráva pro hráče (dialog nebo výsledek interakce)
     */
    @Override
    public String provedPrikaz(String... parametry) {
        if (parametry.length == 0) {
            return "S kým mám mluvit? Musíš zadat jméno postavy.";
        }

        String jmenoPostavy = parametry[0];
        HerniPlan plan = hra.getHerniPlan();
        Prostor aktualniProstor = plan.getAktualniProstor();
        Postava postava = aktualniProstor.getPostava(jmenoPostavy);

        if (postava == null) {
            return "Taková postava tu není.";
        }

        // Speciální interakce podle jména postavy
        String jmeno = postava.getJmeno();

        // Kamarád v Parukářce - past, game over
        if (jmeno.equals("kamarad")) {
            return hra.vyzadejPotvrzeniProhry();
        }

        // Kebabář - dá ti kebab, pokud ho ještě nemáš
        if (jmeno.equals("kebabar")) {
            if (!aktualniProstor.obsahujeVec("kebab") && !plan.getBatoh().obsahuje("kebab")) {
                aktualniProstor.vlozVec(new Vec("kebab", "Kebab. Teplej, mastnej, dokonalej.", true));
                return "Kebabář: \"Hele brácho, vypadáš špatně. Tady máš kebab zadarmo.\"\n"
                     + "Na pult položil kebab.";
            }
            return "Kebabář: \"Už jsem ti jeden dal, ne? Nejsem charita.\"";
        }

        // Opilec - chce cigáro, ale dáš mu kebab.
        // Bere kebab buď z batohu, nebo přímo z prostoru, pokud ho tam hráč položil.
        if (jmeno.equals("opilec")) {
            if (plan.getBatoh().obsahuje("kebab")) {
                plan.getBatoh().odeber("kebab");
                plan.setOpilecPusten(true);
                return "Opilec: \"Nemáš cigá... moment, to je kebab? Dej sem!\"\n"
                     + "Vzal ti kebab z batohu a spokojeně žvýká. Cesta je volná.";
            }
            if (aktualniProstor.obsahujeVec("kebab")) {
                aktualniProstor.odeberVec("kebab");
                plan.setOpilecPusten(true);
                return "Opilec: \"Co to tu leží? Kebab? Dej sem!\"\n"
                     + "Sebral kebab ze země a spokojeně žvýká. Cesta je volná.";
            }
            return "Opilec: \"Heeej... nemáš cigáro? Nebo aspoň něco k jídlu?\"";
        }

        // Pruvodce - využití dědičnosti (DOMÁCÍ ÚKOL TÝDEN 12).
        // Pokud je postava typu Pruvodce, kromě proslovu dá hráči radu.
        if (postava instanceof Pruvodce) {
            Pruvodce pruvodce = (Pruvodce) postava;
            return pruvodce.getJmeno() + ": " + pruvodce.getProslov() + "\n"
                 + pruvodce.daRadu();
        }

        // Ostatní postavy - výchozí proslov
        return postava.getJmeno() + ": " + postava.getProslov();
    }

    /**
     * Vrací název příkazu.
     *
     * @return název příkazu "promluv"
     */
    @Override
    public String getNazev() {
        return NAZEV;
    }
}
