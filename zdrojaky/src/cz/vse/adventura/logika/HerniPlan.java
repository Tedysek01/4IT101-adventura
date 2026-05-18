package cz.vse.adventura.logika;

/**
 * Třída HerniPlan představuje mapu a stav adventury "Noc na Žižkově".
 *
 * Inicializuje všech 12 prostorů žižkovské noci, propojuje je východy,
 * rozmisťuje předměty a postavy, a spravuje batoh hráče a herní příznaky
 * (zda byl opilec puštěn, zda byl kamarád odmítnut).
 *
 * @author Tadeáš
 * @version LS 2025/2026
 */
public class HerniPlan {

    private Prostor aktualniProstor;
    private Batoh batoh;
    private boolean opilecPusten;
    private boolean kamaradOdmitnut;

    /**
     * Konstruktor vytváří herní plán - prostory, propojení, předměty,
     * postavy a prázdný batoh.
     */
    public HerniPlan() {
        batoh = new Batoh();
        opilecPusten = false;
        kamaradOdmitnut = false;
        zalozProstoryHry();
    }

    /**
     * Vytváří všech 12 prostorů, propojuje je východy,
     * rozmisťuje předměty a postavy.
     */
    private void zalozProstoryHry() {
        // === VYTVOŘENÍ PROSTORŮ ===
        Prostor bar = new Prostor("bar",
            "Bar U Vystřelenýho Oka. Hluk, smích, na pódiu někdo zpívá karaoke.\n"
            + "Celý večer jsi předstíral, že tě baví small talk.\n"
            + "Na stole před tebou leží klíče od bytu. Bez nich se domů nedostaneš.");

        Prostor ulicePredBarem = new Prostor("ulice_pred_barem",
            "Ulice před barem. Studený noční vzduch ti konečně dává naději,\n"
            + "že se dostaneš domů. Ticho, jen vzdálený hluk z baru.");

        Prostor krizovatkaFlora = new Prostor("krizovatka_flora",
            "Křižovatka u Flory. Taxikář postává u auta a dívá se na tebe.\n"
            + "Asi vypadáš dostatečně zoufale. Tvář ti zezelenala v záři semaforu.");

        Prostor nocniKebab = new Prostor("nocni_kebab",
            "Noční kebab. Fluorescenční světla, pach grilovanýho masa,\n"
            + "a kebabář, kterej vypadá, že tu stojí od začátku času.\n"
            + "Na pultu leží zapomenutá powerbanka. Tvůj telefon má dvě procenta.");

        Prostor tramvajovaZastavka = new Prostor("tramvajova_zastavka",
            "Tramvajová zastávka. Na tabuli svítí: 'Výluka - náhradní doprava nejede.'\n"
            + "Samozřejmě. Budeš muset jít pěšky přes temnou uličku.\n"
            + "A bez nabitého telefonu tam neuvidíš na špičku nosu.");

        Prostor temnaUlicka = new Prostor("temna_ulicka",
            "Temná ulička. Zkratka přes Žižkov. Díky powerbanku svítíš\n"
            + "telefonem a vidíš cestu mezi graffiti a kontejnery.");

        Prostor okrajVitkova = new Prostor("okraj_vitkova",
            "Okraj Vítkova. Památník tiše trčí do nebe.\n"
            + "Na lavičce sedí opilec a huhlá si něco pro sebe. Mumlá cosi o cigaretách\n"
            + "a o tom, že má hlad. Stojí přesně v cestě dál.");

        Prostor parukarka = new Prostor("parukarka",
            "Hospoda Na Parukářce. Zevnitř se line světlo a smích.\n"
            + "U vchodu stojí tvůj kamarád a mává na tebe.\n"
            + "\"Hééj! Pojď dovnitř na jedno!\" - jeho úsměv je až moc široký.\n"
            + "Něco ti říká, že kdyby ses s ním dal do řeči, do rána se odtud nedostaneš.\n"
            + "Bude lepší ho slušně odmítnout.");

        Prostor nocniPotraviny = new Prostor("nocni_potraviny",
            "Noční potraviny. Zářivky bzučí, regály plné instantních polévek\n"
            + "a energiťáků. Na poličce leží zapomenutá sluchátka a voda.");

        Prostor schody = new Prostor("schody",
            "Stoupání po schodech. Nekonečný kopec nahoru. Nohy bolí,\n"
            + "ale domov je blízko. Každej schod krok blíž k posteli.");

        Prostor tvojeUlice = new Prostor("tvoje_ulice",
            "Tvoje ulice. Znáš tu každou díru v chodníku.\n"
            + "Dveře do baráku jsou na dohled. Skoro tam.");

        Prostor byt = new Prostor("byt",
            "Stojíš před dveřmi svýho bytu. Konečně.\n"
            + "V kapse cítíš studené klíče. Zbývá je jen použít.");

        // === PROPOJENÍ PROSTORŮ (obousměrné) ===
        bar.setVychod(ulicePredBarem);
        ulicePredBarem.setVychod(bar);

        ulicePredBarem.setVychod(krizovatkaFlora);
        krizovatkaFlora.setVychod(ulicePredBarem);

        krizovatkaFlora.setVychod(nocniKebab);
        nocniKebab.setVychod(krizovatkaFlora);

        nocniKebab.setVychod(tramvajovaZastavka);
        tramvajovaZastavka.setVychod(nocniKebab);

        tramvajovaZastavka.setVychod(temnaUlicka);
        temnaUlicka.setVychod(tramvajovaZastavka);

        temnaUlicka.setVychod(okrajVitkova);
        okrajVitkova.setVychod(temnaUlicka);

        okrajVitkova.setVychod(parukarka);
        parukarka.setVychod(okrajVitkova);

        parukarka.setVychod(nocniPotraviny);
        nocniPotraviny.setVychod(parukarka);

        nocniPotraviny.setVychod(schody);
        schody.setVychod(nocniPotraviny);

        schody.setVychod(tvojeUlice);
        tvojeUlice.setVychod(schody);

        tvojeUlice.setVychod(byt);
        byt.setVychod(tvojeUlice);

        // === PŘEDMĚTY ===
        // Předměty vytváří VecFactory (návrhový vzor Factory - DOMÁCÍ ÚKOL TÝDEN 12)
        bar.vlozVec(VecFactory.vytvorKlice());
        bar.vlozVec(VecFactory.vytvorBarovyStul());

        nocniKebab.vlozVec(VecFactory.vytvorPowerbank());

        tramvajovaZastavka.vlozVec(VecFactory.vytvorAutomatNaJizdenky());

        nocniPotraviny.vlozVec(VecFactory.vytvorSluchatka());
        // Voda je KonzumovatelnaVec (dědičnost - DOMÁCÍ ÚKOL TÝDEN 12)
        nocniPotraviny.vlozVec(VecFactory.vytvorVodu());

        // === POSTAVY ===
        krizovatkaFlora.vlozPostavu(new Postava("taxikar",
            "\"Kampak, mladej? Sto padesát na Žižkov.\" Nemáš cash. Smůla."));

        nocniKebab.vlozPostavu(new Postava("kebabar",
            "\"Hele brácho, dáš si? Vypadáš, že to potřebuješ.\""));

        parukarka.vlozPostavu(new Postava("kamarad",
            "\"Pojď dovnitř na jedno! Co se máš, vždyť je pátek!\""));

        okrajVitkova.vlozPostavu(new Postava("opilec",
            "\"Heeej... nemáš cigáro? Nebo aspoň něco k jídlu?\""));

        // Prodavač v nočních potravinách je Pruvodce (dědičnost - DOMÁCÍ ÚKOL TÝDEN 12)
        // Pruvodce navíc umí dát hráči radu, jak postupovat dál.
        nocniPotraviny.vlozPostavu(new Pruvodce("prodavac",
            "\"Dobrý večer. Něco hledáte?\"",
            "Prodavač se naklání blíž: \"Mladej, vodu si vemte. A jak dojdete domů, klíče už víte kam.\""));

        // === STARTOVNÍ POZICE ===
        aktualniProstor = bar;
    }

    /**
     * Vrací odkaz na aktuální prostor, ve kterém se hráč nachází.
     *
     * @return aktuální prostor
     */
    public Prostor getAktualniProstor() {
        return aktualniProstor;
    }

    /**
     * Nastaví aktuální prostor (při přechodu mezi prostory).
     *
     * @param prostor nový aktuální prostor
     */
    public void setAktualniProstor(Prostor prostor) {
        aktualniProstor = prostor;
    }

    /**
     * Vrací batoh hráče.
     *
     * @return batoh hráče
     */
    public Batoh getBatoh() {
        return batoh;
    }

    /**
     * Zjistí, zda byl opilec na Vítkově puštěn (dostal kebab).
     *
     * @return true pokud opilec uvolnil cestu
     */
    public boolean isOpilecPusten() {
        return opilecPusten;
    }

    /**
     * Nastaví příznak, že opilec byl puštěn.
     *
     * @param opilecPusten true pokud opilec uvolnil cestu
     */
    public void setOpilecPusten(boolean opilecPusten) {
        this.opilecPusten = opilecPusten;
    }

    /**
     * Zjistí, zda byl kamarád v Parukářce odmítnut.
     *
     * @return true pokud hráč odmítl kamaráda
     */
    public boolean isKamaradOdmitnut() {
        return kamaradOdmitnut;
    }

    /**
     * Nastaví příznak, že kamarád byl odmítnut.
     *
     * @param kamaradOdmitnut true pokud hráč odmítl kamaráda
     */
    public void setKamaradOdmitnut(boolean kamaradOdmitnut) {
        this.kamaradOdmitnut = kamaradOdmitnut;
    }
}
