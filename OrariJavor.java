
public class OrariJavor {

    public static void main(String[] args) {

        String[][] orari = {
            {"E Hene", "Mesim", "Detyra", "Pushim"},
            {"E Marte", "Mesim", "Studim", "Argetim"},
            {"E Merkure", "Mesim", "Lexim", "Pushim"},
            {"E Enjte", "Mesim", "Programim", "Argetim"},
            {"E Premte", "Studim", "Mesim", "Pushim"},
            {"E Shtune", "Sport", "Sheti", "Argetim"},
            {"E Diele", "Pushim", "Familje", "Lexim"}
        };

        System.out.println("ORARI PERSONAL JAVOR");

        for (int i = 0; i < orari.length; i++) {

            System.out.println("\n" + orari[i][0]);

            for (int j = 1; j < orari[i].length; j++) {
                System.out.println("- " + orari[i][j]);
            }
        }
    }
}
