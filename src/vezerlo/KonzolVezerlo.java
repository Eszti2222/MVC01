package vezerlo;

import modell.Modell;
import nezet.KonzolNezet;

public class KonzolVezerlo {

    private Modell modell;
    private KonzolNezet nezet;

    /* DEPENDEMCY IMJECTIONS itt nincs DI, a vezerlo példányosítja a modellt
    */
    

    public KonzolVezerlo(Modell modell, KonzolNezet nezet) {
        this.nezet = nezet;
        this.modell = new Modell("Hello MVC!");
        nezet.mutatAdat(modell.getAdat());

    }
}
