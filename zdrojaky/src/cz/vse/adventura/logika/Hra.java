package cz.vse.adventura.logika;

/**
 * Třída Hra představuje hlavní logiku adventury "Noc na Žižkově".
 *
 * Vytváří herní plán (mapu Žižkova), registruje všechny příkazy
 * a řídí průběh hry včetně vyhodnocení výhry a prohry.
 *
 * @author Tadeáš
 * @version LS 2025/2026
 */
public class Hra implements IHra {

    private SeznamPrikazu platnePrikazy;
    private HerniPlan herniPlan;
    private boolean konecHry = false;
    private boolean cekaNaPotvrzeniProhry = false;

    // === DOMÁCÍ ÚKOL TÝDEN 12: Návrhový vzor Enum (VysledekHry) ===
    // Místo dvou boolean flagů (vyhra, prohra) používáme jednu enum proměnnou.
    private VysledekHry vysledek = VysledekHry.HRAJE_SE;

    /**
     * Vytváří hru - inicializuje herní plán a registruje všechny příkazy.
     */
    public Hra() {
        herniPlan = new HerniPlan();
        platnePrikazy = new SeznamPrikazu();

        // Základní příkazy z base projektu
        platnePrikazy.vlozPrikaz(new PrikazNapoveda(platnePrikazy));
        platnePrikazy.vlozPrikaz(new PrikazJdi(herniPlan));
        platnePrikazy.vlozPrikaz(new PrikazKonec(this));

        // Nové příkazy pro Noc na Žižkově
        platnePrikazy.vlozPrikaz(new PrikazSeber(herniPlan));
        platnePrikazy.vlozPrikaz(new PrikazPoloz(herniPlan));
        platnePrikazy.vlozPrikaz(new PrikazInventar(herniPlan));
        platnePrikazy.vlozPrikaz(new PrikazVypis(herniPlan));
        platnePrikazy.vlozPrikaz(new PrikazPromluv(this));
        platnePrikazy.vlozPrikaz(new PrikazPouzij(this));
        platnePrikazy.vlozPrikaz(new PrikazOdmitni(herniPlan));
    }

    /**
     * Vrátí úvodní zprávu pro hráče - nastavuje atmosféru hry.
     *
     * @return uvítací text s popisem startovního prostoru
     */
    public String vratUvitani() {
        return "=== NOC NA ŽIŽKOVĚ ===\n\n"
             + "Je půlnoc, stojíš v baru U Vystřelenýho Oka.\n"
             + "Celý večer jsi předstíral, že tě baví small talk.\n"
             + "Teď chceš jediný - domů do postele.\n"
             + "Problém je, že Žižkov v noci má jiné plány.\n\n"
             + "=== JAK HRÁT ===\n"
             + "Piš příkazy a stiskni Enter. Příkazy:\n"
             + "  jdi <místo>      - jdi někam (např. 'jdi ulice_pred_barem')\n"
             + "  seber <věc>      - seber předmět (např. 'seber klice')\n"
             + "  poloz <věc>      - polož předmět z batohu\n"
             + "  inventar         - co máš v batohu\n"
             + "  vypis <co>       - vypiš stav (např. 'vypis prostor' nebo 'vypis batoh')\n"
             + "  promluv <osoba>  - mluv s postavou (např. 'promluv kebabar')\n"
             + "  pouzij <věc>     - použi předmět (např. 'pouzij klice')\n"
             + "  odmitni          - odmítni něčí nabídku\n"
             + "  napoveda         - zobrazí nápovědu a tipy\n"
             + "  konec            - ukončí hru\n\n"
             + "TIP: Podívej se, co je v místnosti (věci, východy, postavy)\n"
             + "     a reaguj na to. Začni tím, že sebereš klíče ze stolu!\n\n"
             + herniPlan.getAktualniProstor().dlouhyPopis();
    }

    /**
     * Vrátí závěrečnou zprávu podle toho, jak hra skončila.
     *
     * @return epilog - výhra, prohra, nebo dobrovolný konec
     */
    public String vratEpilog() {
        // Použití enum VysledekHry místo dvou booleanů - DOMÁCÍ ÚKOL TÝDEN 12
        switch (vysledek) {
            case VYHRA:
                return "\n=== VYHRÁL JSI! ===\n"
                     + "Jsi doma. Žižkov v noci poražen. Dobrou noc.";
            case PROHRA:
                return "\n=== PROHRÁL JSI ===\n"
                     + "Noc na Žižkově vyhrála. Příště to zkus jinak.";
            default:
                return "Tak ahoj. Žižkov v noci na tebe počká.";
        }
    }

    /**
     * Vrací true, pokud hra skončila (výhrou, prohrou nebo příkazem konec).
     *
     * @return true pokud hra skončila
     */
    public boolean konecHry() {
        return konecHry;
    }

    /**
     * Zpracuje řetězec příkazu od hráče - rozdělí na příkaz a parametry,
     * najde odpovídající příkaz a provede ho.
     *
     * @param radek text zadaný hráčem
     * @return odpověď hry na příkaz
     */
    public String zpracujPrikaz(String radek) {
        String vstup = radek.trim();

        if (vstup.isEmpty()) {
            return "Napiš příkaz. Zkus 'napoveda' pro seznam příkazů.";
        }

        String[] slova = vstup.split("[ \t]+");
        // Sjednotíme zápis na malá písmena, ať funguje SEBER i seber.
        String slovoPrikazu = slova[0].toLowerCase();

        if (cekaNaPotvrzeniProhry) {
            return zpracujPotvrzeniProhry(slovoPrikazu);
        }

        // Aliasy - akceptujeme i lidštější varianty příkazů.
        slovoPrikazu = prelozAlias(slovoPrikazu);

        String[] parametry = new String[slova.length - 1];
        for (int i = 0; i < parametry.length; i++) {
            parametry[i] = slova[i + 1];
        }
        String textKVypsani = " .... ";
        if (platnePrikazy.jePlatnyPrikaz(slovoPrikazu)) {
            IPrikaz prikaz = platnePrikazy.vratPrikaz(slovoPrikazu);
            textKVypsani = prikaz.provedPrikaz(parametry);
        } else {
            textKVypsani = "Neznámý příkaz '" + slovoPrikazu + "'. Napiš 'napoveda' pro seznam příkazů.";
        }
        return textKVypsani;
    }

    /**
     * Spustí potvrzení nebezpečné akce, která by vedla k prohře.
     *
     * @return otázka pro hráče s možností potvrdit nebo zrušit akci
     */
    String vyzadejPotvrzeniProhry() {
        cekaNaPotvrzeniProhry = true;
        return "Kamarád tě začne tahat dovnitř.\n"
             + "Tohle pravděpodobně ukončí hru prohrou.\n\n"
             + "Opravdu tohle chceš udělat?\n"
             + "Napiš 'ano' pro potvrzení nebo 'ne' pro zrušení.";
    }

    /**
     * Zpracuje odpověď na potvrzení proherní akce.
     *
     * @param odpoved hráčova odpověď
     * @return výsledek potvrzení
     */
    private String zpracujPotvrzeniProhry(String odpoved) {
        switch (odpoved) {
            case "ano":
            case "a":
            case "jo":
            case "yes":
            case "y":
                cekaNaPotvrzeniProhry = false;
                setProhra(true);
                setKonecHry(true);
                return "\"Ty jdeš DOMŮ? Ne ne ne, pojď dovnitř na jedno!\"\n"
                     + "Kamarád tě vtáhne dovnitř. Jedna se mění v pět, pak v deset.\n"
                     + "Domů se dostaneš až ráno. Noc na Žižkově vyhrála.\n"
                     + "\nGAME OVER";
            case "ne":
            case "n":
            case "no":
                cekaNaPotvrzeniProhry = false;
                return "Rozmyslel ses včas. Kamaráda necháváš mávat.\n"
                     + "Jestli chceš projít dál, použij příkaz 'odmitni'.";
            default:
                return "Nejprve odpověz 'ano' nebo 'ne'.\n"
                     + "Opravdu chceš jít s kamarádem na jedno?";
        }
    }

    /**
     * Přeloží uživatelsky přirozenější zápis příkazu na ten, který hra zná.
     * Např. 'help' nebo 'pomoc' → 'napoveda'. Pokud alias není definován,
     * vrátí původní text beze změny.
     *
     * @param prikaz vstupní slovo příkazu (malými písmeny)
     * @return název příkazu, který hra zná
     */
    private String prelozAlias(String prikaz) {
        switch (prikaz) {
            case "help":
            case "pomoc":
            case "h":
                return "napoveda";
            case "mluv":
                return "promluv";
            case "vezmi":
            case "sebrat":
                return "seber";
            case "polož":
                return "poloz";
            case "i":
                return "inventar";
            case "ukonci":
            case "quit":
            case "exit":
                return "konec";
            default:
                return prikaz;
        }
    }

    /**
     * Nastaví konec hry.
     *
     * @param konecHry true = hra končí
     */
    void setKonecHry(boolean konecHry) {
        this.konecHry = konecHry;
        if (konecHry && vysledek == VysledekHry.HRAJE_SE) {
            vysledek = VysledekHry.UKONCENO;
        }
    }

    /**
     * Vrací odkaz na herní plán.
     *
     * @return herní plán
     */
    public HerniPlan getHerniPlan() {
        return herniPlan;
    }

    /**
     * Vrací aktuální stav hry (HRAJE_SE, VYHRA, PROHRA, UKONCENO).
     *
     * @return enum stavu hry
     */
    public VysledekHry getVysledek() {
        return vysledek;
    }

    /**
     * Zjistí, zda hráč vyhrál.
     *
     * @return true pokud hráč vyhrál
     */
    public boolean isVyhra() {
        return vysledek == VysledekHry.VYHRA;
    }

    /**
     * Nastaví příznak výhry.
     *
     * @param vyhra true = hráč vyhrál
     */
    public void setVyhra(boolean vyhra) {
        if (vyhra) {
            this.vysledek = VysledekHry.VYHRA;
        }
    }

    /**
     * Zjistí, zda hráč prohrál.
     *
     * @return true pokud hráč prohrál
     */
    public boolean isProhra() {
        return vysledek == VysledekHry.PROHRA;
    }

    /**
     * Nastaví příznak prohry.
     *
     * @param prohra true = hráč prohrál
     */
    public void setProhra(boolean prohra) {
        if (prohra) {
            this.vysledek = VysledekHry.PROHRA;
        }
    }
}
