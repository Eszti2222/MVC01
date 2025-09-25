
package vezerlo;

import modell.Modell;
import nezet.KonzolNezet;

public class KonzolVezerlo {
    private Modell modell;
    private KonzolNezet nezet;
/* DEPENDEMCY IMJECTIONS itt nincs DI, a vezerlo példányosítja a modellt*/
    
    public KonzolVezerlo(Modell modell) {
        this.modell = new Modell("Hello MVC!");
        this.nezet = nezet;
        nezet.mutat(modell.getAdat());
    }
}
