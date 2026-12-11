import dao.Depot;
import enums.*;
import model.*;
import service.AnnonceService;
import java.time.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Utilisateur utilisateur = new Utilisateur(Depot.utilisateurs.nouvelId(), "Amine", "amine@example.com", "demo", Role.UTILISATEUR, null);
        Depot.utilisateurs.sauvegarder(utilisateur);
        try (var service = new AnnonceService(); var clavier = new Scanner(System.in)) {
            System.out.println("=== Lost & Found ===\n1. Publier une annonce\n2. Rechercher des annonces\n3. Quitter");
            boolean continuer = true;
            while (continuer) {
                System.out.print("Choix : ");
                if (!clavier.hasNextLine()) break;
                switch (clavier.nextLine().trim()) {
                    case "1" -> publier(clavier, utilisateur.id(), service);
                    case "2" -> { System.out.print("Mot-clé : "); String terme = clavier.nextLine(); service.rechercher(terme).forEach(System.out::println); }
                    case "3" -> continuer = false;
                    default -> System.out.println("Choix invalide.");
                }
            }
        }
    }
    private static void publier(Scanner clavier, long utilisateurId, AnnonceService service) {
        try {
            System.out.print("Type (PERDU/TROUVE) : "); TypeAnnonce type = TypeAnnonce.valueOf(clavier.nextLine().trim().toUpperCase());
            System.out.print("Titre : "); String titre = clavier.nextLine();
            System.out.print("Description : "); String description = clavier.nextLine();
            System.out.print("Catégorie : "); String categorie = clavier.nextLine();
            System.out.print("Lieu : "); String lieu = clavier.nextLine();
            System.out.print("Date (AAAA-MM-JJ, vide si inconnue) : "); String dateTexte = clavier.nextLine();
            LocalDate date = dateTexte.isBlank() ? null : LocalDate.parse(dateTexte);
            Annonce annonce = new Annonce(Depot.annonces.nouvelId(), utilisateurId, type, titre, description, categorie, lieu, date, StatutAnnonce.ACTIVE, null, List.of());
            var resultats = service.publier(annonce).join();
            System.out.println("Annonce publiée : " + annonce);
            if (resultats.isEmpty()) System.out.println("Aucune correspondance pour le moment.");
            resultats.forEach(c -> System.out.printf(Locale.ROOT, "Correspondance #%d : annonce #%d / #%d, score %.0f%%%n", c.id(), c.annoncePerdueId(), c.annonceTrouveeId(), c.score()*100));
        } catch (IllegalArgumentException e) { System.out.println("Saisie invalide : " + e.getMessage()); }
    }
}
