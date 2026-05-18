/* Soubor je ulozen v kodovani UTF-8.
 * Kontrola kódování: Příliš žluťoučký kůň úpěl ďábelské ódy. */
package cz.vse.adventura;



import cz.vse.adventura.logika.Hra;
import cz.vse.adventura.logika.IHra;
import cz.vse.adventura.uiText.TextoveRozhrani;

/*******************************************************************************
 * Třída Start je hlavní třídou projektu, který představuje textovou
 * adventuru "Noc na Žižkově".
 *
 * Bez argumentů spustí hru interaktivně. Pokud je předán parametr,
 * bere ho jako cestu k souboru s příkazy a hru sehraje automaticky.
 *
 * @author    Jarmila Pavlíčková, Tadeáš
 * @version   LS 2025/2026
 */
public class Start
{
    /***************************************************************************
     * Metoda, prostřednictvím níž se spouští celá aplikace.
     *
     * @param args volitelný jeden parametr - cesta k souboru s příkazy
     */
    public static void main(String[] args)
    {
        IHra hra = new Hra();
        TextoveRozhrani ui = new TextoveRozhrani(hra);

        if (args.length == 0) {
            ui.hraj();
        } else {
            ui.hrajZeSouboru(args[0]);
        }
    }
}
