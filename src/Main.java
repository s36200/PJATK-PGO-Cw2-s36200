public class Main {
    public static void main(String[] args) {
        Biblioteka mojaBiblioteka = new Biblioteka(10);
        Ksiazka k1 = new Ksiazka("Wiedźmin", "Andrzej Sapkowski", 350, true);
        Ksiazka k2 = new Ksiazka("Hobbit", "J.R.R. Tolkien", 310, true);
        Ksiazka k3 = new Ksiazka("Czysty Kod", "Robert C. Martin", 460, true);

        mojaBiblioteka.dodajKsiazke(k1);
        mojaBiblioteka.dodajKsiazke(k2);
        mojaBiblioteka.dodajKsiazke(k3);

        Czytelnik czytelnik1 = new Czytelnik("Jan", "Kowalski", 1001);
        Czytelnik czytelnik2 = new Czytelnik("Anna", "Nowak", 1002);
        
        System.out.println("=== Stan początkowy biblioteki ===");
        mojaBiblioteka.wypiszDostepneKsiazki();
        System.out.println("Liczba dostępnych książek: " + mojaBiblioteka.policzDostepneKsiazki());
        System.out.println("\n--- Akcja: Wypożyczanie ---");
        mojaBiblioteka.wypozyczKsiazke("Wiedźmin", czytelnik1);
        System.out.println("\n=== Stan po wypożyczeniu ===");
        mojaBiblioteka.wypiszDostepneKsiazki();
        czytelnik1.wypiszDane();
        System.out.println("\n--- Akcja: Zwrot ---");
        mojaBiblioteka.zwrocKsiazke("Wiedźmin", czytelnik1);
        System.out.println("\n=== Stan końcowy ===");
        mojaBiblioteka.wypiszDostepneKsiazki();
        System.out.println("Finalna liczba dostępnych książek: " + mojaBiblioteka.policzDostepneKsiazki());
    }
}