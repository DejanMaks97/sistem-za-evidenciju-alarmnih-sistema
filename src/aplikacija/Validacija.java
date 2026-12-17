package aplikacija;

public class Validacija {

    public static boolean proveriPodatke(
            String naziv,
            String adresa,
            String opis) {

        return nijePrazno(naziv)
                && nijePrazno(adresa)
                && nijePrazno(opis);
    }

    private static boolean nijePrazno(String vrednost) {
        return vrednost != null && !vrednost.trim().isEmpty();
    }
}