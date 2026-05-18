package cz.vse.adventura.logika;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Testovací třída pro komplexní otestování hry "Noc na Žižkově".
 *
 * Testuje:
 * - kompletní průchod hrou (výhra)
 * - maximální kapacitu batohu (4 předměty)
 * - nepřenositelné věci nejde sebrat
 * - bez klíčů nemůžeš vyhrát
 * - bez powerbanky neprojdeš temnou uličkou
 * - game over u kamaráda v Parukářce
 *
 * @author Tadeáš
 * @version LS 2025/2026
 */
public class HraTest {

    private Hra hra;

    @BeforeEach
    public void setUp() {
        hra = new Hra();
    }

    /**
     * Test kompletního průchodu hrou - od baru po byt.
     * Hráč sebere klíče, powerbank, promluví s kebabářem, sebere kebab,
     * projde temnou uličkou, dá kebab opilci, odmítne kamaráda,
     * dojde do bytu a použije klíče → výhra.
     */
    @Test
    public void testKompletniPruchod() {
        // Start v baru
        assertEquals("bar", hra.getHerniPlan().getAktualniProstor().getNazev());

        // Seber klíče
        hra.zpracujPrikaz("seber klice");
        assertTrue(hra.getHerniPlan().getBatoh().obsahuje("klice"));

        // Jdi do kebabárny přes ulici a křižovatku
        hra.zpracujPrikaz("jdi ulice_pred_barem");
        hra.zpracujPrikaz("jdi krizovatka_flora");
        hra.zpracujPrikaz("jdi nocni_kebab");
        assertEquals("nocni_kebab", hra.getHerniPlan().getAktualniProstor().getNazev());

        // Seber powerbank
        hra.zpracujPrikaz("seber powerbank");
        assertTrue(hra.getHerniPlan().getBatoh().obsahuje("powerbank"));

        // Promluv s kebabářem a seber kebab
        hra.zpracujPrikaz("promluv kebabar");
        hra.zpracujPrikaz("seber kebab");
        assertTrue(hra.getHerniPlan().getBatoh().obsahuje("kebab"));

        // Jdi na zastávku a do temné uličky (teď máme powerbank)
        hra.zpracujPrikaz("jdi tramvajova_zastavka");
        hra.zpracujPrikaz("jdi temna_ulicka");
        assertEquals("temna_ulicka", hra.getHerniPlan().getAktualniProstor().getNazev());

        // Jdi na okraj Vítkova
        hra.zpracujPrikaz("jdi okraj_vitkova");

        // Promluv s opilcem - dej mu kebab
        hra.zpracujPrikaz("promluv opilec");
        assertTrue(hra.getHerniPlan().isOpilecPusten());
        assertFalse(hra.getHerniPlan().getBatoh().obsahuje("kebab"));

        // Jdi na Parukářku
        hra.zpracujPrikaz("jdi parukarka");
        assertEquals("parukarka", hra.getHerniPlan().getAktualniProstor().getNazev());

        // Odmítni kamaráda
        hra.zpracujPrikaz("odmitni");
        assertTrue(hra.getHerniPlan().isKamaradOdmitnut());

        // Projdi do bytu
        hra.zpracujPrikaz("jdi nocni_potraviny");
        hra.zpracujPrikaz("jdi schody");
        hra.zpracujPrikaz("jdi tvoje_ulice");
        hra.zpracujPrikaz("jdi byt");
        assertEquals("byt", hra.getHerniPlan().getAktualniProstor().getNazev());

        // Použij klíče - výhra
        assertFalse(hra.konecHry());
        hra.zpracujPrikaz("pouzij klice");
        assertTrue(hra.konecHry());
        assertTrue(hra.isVyhra());
    }

    /**
     * Test, že batoh unese maximálně 4 předměty.
     */
    @Test
    public void testMaxKapacitaBatohu() {
        Batoh batoh = new Batoh();

        assertTrue(batoh.vloz(new Vec("vec1", "test", true)));
        assertTrue(batoh.vloz(new Vec("vec2", "test", true)));
        assertTrue(batoh.vloz(new Vec("vec3", "test", true)));
        assertTrue(batoh.vloz(new Vec("vec4", "test", true)));

        // Pátá věc se nevejde
        assertFalse(batoh.vloz(new Vec("vec5", "test", true)));
        assertEquals(4, batoh.getPocet());
    }

    /**
     * Test, že výpis inventáře odděluje předměty čárkou.
     */
    @Test
    public void testVypisInventareOddelujeCarkou() {
        Batoh batoh = new Batoh();

        batoh.vloz(new Vec("vec1", "test", true));
        batoh.vloz(new Vec("vec2", "test", true));

        String vypis = batoh.vypisObsah();

        assertTrue(vypis.startsWith("V batohu máš: "));
        assertTrue(vypis.contains("vec1"));
        assertTrue(vypis.contains("vec2"));
        assertTrue(vypis.contains(", "));
    }

    /**
     * Test, že nepřenositelné věci nejde sebrat.
     */
    @Test
    public void testNeprenositelnaVec() {
        // barovy_stul je v baru a je nepřenositelný
        assertEquals("bar", hra.getHerniPlan().getAktualniProstor().getNazev());
        String odpoved = hra.zpracujPrikaz("seber barovy_stul");
        assertTrue(odpoved.contains("neuneseš"));
        assertFalse(hra.getHerniPlan().getBatoh().obsahuje("barovy_stul"));
    }

    /**
     * Test, že dobrovolné ukončení nastaví stav hry na UKONCENO.
     */
    @Test
    public void testDobrovolneUkonceni() {
        hra.zpracujPrikaz("konec");

        assertTrue(hra.konecHry());
        assertEquals(VysledekHry.UKONCENO, hra.getVysledek());
        assertFalse(hra.isVyhra());
        assertFalse(hra.isProhra());
    }

    /**
     * Test, že bez klíčů nemůžeš vyhrát - u bytu nelze použít klíče.
     */
    @Test
    public void testBezKlicuNevyhrajes() {
        // Dojdi do bytu bez klíčů (přeskočíme přes zpracujPrikaz a nastavíme přímo)
        // Pro jednoduchost testujeme přímo: v bytu bez klíčů nelze vyhrát
        Hra testHra = new Hra();
        HerniPlan plan = testHra.getHerniPlan();

        // Seber powerbank a kebab pro průchod
        plan.getBatoh().vloz(new Vec("powerbank", "test", true));
        Vec kebab = new Vec("kebab", "test", true);
        plan.getBatoh().vloz(kebab);

        // Projdi celou cestu
        testHra.zpracujPrikaz("jdi ulice_pred_barem");
        testHra.zpracujPrikaz("jdi krizovatka_flora");
        testHra.zpracujPrikaz("jdi nocni_kebab");
        testHra.zpracujPrikaz("jdi tramvajova_zastavka");
        testHra.zpracujPrikaz("jdi temna_ulicka");
        testHra.zpracujPrikaz("jdi okraj_vitkova");
        testHra.zpracujPrikaz("promluv opilec");
        testHra.zpracujPrikaz("jdi parukarka");
        testHra.zpracujPrikaz("odmitni");
        testHra.zpracujPrikaz("jdi nocni_potraviny");
        testHra.zpracujPrikaz("jdi schody");
        testHra.zpracujPrikaz("jdi tvoje_ulice");
        testHra.zpracujPrikaz("jdi byt");

        // Zkus použít klíče - nemáš je
        String odpoved = testHra.zpracujPrikaz("pouzij klice");
        assertTrue(odpoved.contains("Nemáš"));
        assertFalse(testHra.konecHry());
        assertFalse(testHra.isVyhra());
    }

    /**
     * Test, že bez powerbanky neprojdeš temnou uličkou.
     */
    @Test
    public void testBezPowerbankyNeprojdes() {
        // Dojdi k tramvajové zastávce bez powerbanky
        hra.zpracujPrikaz("jdi ulice_pred_barem");
        hra.zpracujPrikaz("jdi krizovatka_flora");
        hra.zpracujPrikaz("jdi nocni_kebab");
        hra.zpracujPrikaz("jdi tramvajova_zastavka");

        // Zkus jít do temné uličky bez powerbanky
        String odpoved = hra.zpracujPrikaz("jdi temna_ulicka");
        assertTrue(odpoved.contains("tma") || odpoved.contains("telefon"));

        // Hráč zůstal na zastávce
        assertEquals("tramvajova_zastavka", hra.getHerniPlan().getAktualniProstor().getNazev());
    }

    /**
     * Test game over - hráč promluví s kamarádem v Parukářce.
     */
    @Test
    public void testGameOverKamarad() {
        // Rychlý průchod do Parukářky
        hra.getHerniPlan().getBatoh().vloz(new Vec("powerbank", "test", true));
        hra.getHerniPlan().getBatoh().vloz(new Vec("kebab", "test", true));

        hra.zpracujPrikaz("jdi ulice_pred_barem");
        hra.zpracujPrikaz("jdi krizovatka_flora");
        hra.zpracujPrikaz("jdi nocni_kebab");
        hra.zpracujPrikaz("jdi tramvajova_zastavka");
        hra.zpracujPrikaz("jdi temna_ulicka");
        hra.zpracujPrikaz("jdi okraj_vitkova");
        hra.zpracujPrikaz("promluv opilec");
        hra.zpracujPrikaz("jdi parukarka");

        // Promluv s kamarádem - hra se nejdřív zeptá na potvrzení
        String odpoved = hra.zpracujPrikaz("promluv kamarad");
        assertTrue(odpoved.contains("Opravdu"));
        assertFalse(hra.konecHry());
        assertFalse(hra.isProhra());

        // Potvrzení proherní akce - game over
        odpoved = hra.zpracujPrikaz("ano");
        assertTrue(odpoved.contains("GAME OVER"));
        assertTrue(hra.konecHry());
        assertTrue(hra.isProhra());
    }

    /**
     * Test, že proherní rozhovor s kamarádem jde zrušit.
     */
    @Test
    public void testKamaradJdeZrusit() {
        hra.getHerniPlan().getBatoh().vloz(new Vec("powerbank", "test", true));
        hra.getHerniPlan().getBatoh().vloz(new Vec("kebab", "test", true));

        hra.zpracujPrikaz("jdi ulice_pred_barem");
        hra.zpracujPrikaz("jdi krizovatka_flora");
        hra.zpracujPrikaz("jdi nocni_kebab");
        hra.zpracujPrikaz("jdi tramvajova_zastavka");
        hra.zpracujPrikaz("jdi temna_ulicka");
        hra.zpracujPrikaz("jdi okraj_vitkova");
        hra.zpracujPrikaz("promluv opilec");
        hra.zpracujPrikaz("jdi parukarka");

        String odpoved = hra.zpracujPrikaz("promluv kamarad");
        assertTrue(odpoved.contains("Opravdu"));

        odpoved = hra.zpracujPrikaz("ne");
        assertTrue(odpoved.contains("Rozmyslel"));
        assertFalse(hra.konecHry());
        assertFalse(hra.isProhra());

        hra.zpracujPrikaz("odmitni");
        odpoved = hra.zpracujPrikaz("jdi nocni_potraviny");
        assertTrue(odpoved.contains("Noční potraviny"));
        assertEquals("nocni_potraviny", hra.getHerniPlan().getAktualniProstor().getNazev());
    }

    /**
     * Test, že opilec blokuje cestu bez kebabу.
     */
    @Test
    public void testOpilecBlokujeBezKebabu() {
        hra.getHerniPlan().getBatoh().vloz(new Vec("powerbank", "test", true));

        hra.zpracujPrikaz("jdi ulice_pred_barem");
        hra.zpracujPrikaz("jdi krizovatka_flora");
        hra.zpracujPrikaz("jdi nocni_kebab");
        hra.zpracujPrikaz("jdi tramvajova_zastavka");
        hra.zpracujPrikaz("jdi temna_ulicka");
        hra.zpracujPrikaz("jdi okraj_vitkova");

        // Zkus jít na Parukářku bez toho, aby opilec dostal kebab
        String odpoved = hra.zpracujPrikaz("jdi parukarka");
        assertTrue(odpoved.contains("blokuje") || odpoved.contains("Opilec"));
        assertEquals("okraj_vitkova", hra.getHerniPlan().getAktualniProstor().getNazev());
    }
}
