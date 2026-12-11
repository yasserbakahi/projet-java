package service;

import dao.Depot;
import enums.*;
import model.*;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.stream.*;

public class MatchingService {
    public List<Correspondance> trouverCorrespondances(Annonce cible) {
        TypeAnnonce typeOppose = cible.type() == TypeAnnonce.PERDU ? TypeAnnonce.TROUVE : TypeAnnonce.PERDU;
        return Depot.annonces.trouverTout().stream()
            .filter(a -> a.type() == typeOppose && a.statut() == StatutAnnonce.ACTIVE)
            .map(a -> cible.type() == TypeAnnonce.PERDU ? creer(cible, a) : creer(a, cible))
            .filter(c -> c.score() >= 0.25)
            .sorted(Comparator.comparingDouble(Correspondance::score).reversed())
            .toList();
    }
    private Correspondance creer(Annonce perdue, Annonce trouvee) {
        double categorie = egal(perdue.categorie(), trouvee.categorie()) ? 0.45 : 0;
        double lieu = egal(perdue.lieu(), trouvee.lieu()) ? 0.25 : 0;
        long jours = perdue.dateEvenement() == null || trouvee.dateEvenement() == null ? 365 : Math.abs(ChronoUnit.DAYS.between(perdue.dateEvenement(), trouvee.dateEvenement()));
        double date = Math.max(0, 0.2 * (1.0 - Math.min(jours, 30) / 30.0));
        Set<String> mots = Arrays.stream((perdue.titre()+" "+Objects.toString(perdue.description(),"")).toLowerCase().split("\\W+"))
            .filter(m -> m.length() > 2).collect(Collectors.toSet());
        Set<String> autres = Arrays.stream((trouvee.titre()+" "+Objects.toString(trouvee.description(),"")).toLowerCase().split("\\W+"))
            .filter(m -> m.length() > 2).collect(Collectors.toSet());
        double texte = mots.isEmpty() ? 0 : 0.1 * mots.stream().filter(autres::contains).count() / mots.size();
        return new Correspondance(Depot.correspondances.nouvelId(), perdue.id(), trouvee.id(), Math.min(1, categorie+lieu+date+texte), StatutCorrespondance.PROPOSEE, null);
    }
    private boolean egal(String a, String b) { return a != null && b != null && a.equalsIgnoreCase(b); }
}
