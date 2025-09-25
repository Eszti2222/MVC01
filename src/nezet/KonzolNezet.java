package nezet;

import java.util.Scanner;

public class KonzolNezet {

    private static final Scanner sc = new Scanner(System.in);

    public String bekerAdat(String kerdes) {
        mutatAdat(kerdes);
        return sc.nextLine();
    }

    public String bekerAdat() {
        return bekerAdat("Adat bekérése: ");
    }

    public void mutatAdat(String uzenet) {
        System.out.print(uzenet);

    }
}
