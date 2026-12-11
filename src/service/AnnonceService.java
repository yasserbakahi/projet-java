package service;

import dao.Depot;
import model.*;
import java.util.*;
import java.util.concurrent.*;

public class AnnonceService implements AutoCloseable {
    private final ExecutorService calculateur = Executors.newSingleThreadExecutor(r -> new Thread(r, "matching-annonces"));
    private final MatchingService matching = new MatchingService();
    public List<Annonce> rechercher(String motCle) {
        String recherche = Objects.toString(motCle, "").toLowerCase();
        return Depot.annonces.trouverTout().stream().filter(a -> (a.titre()+" "+a.description()+" "+a.categorie()+" "+a.lieu()).toLowerCase().contains(recherche)).toList();
    }
    public CompletableFuture<List<Correspondance>> publier(Annonce annonce) {
        Depot.annonces.sauvegarder(annonce);
        return CompletableFuture.supplyAsync(() -> matching.trouverCorrespondances(annonce), calculateur)
            .thenApply(resultats -> { resultats.forEach(Depot.correspondances::sauvegarder); return resultats; });
    }
    @Override public void close() { calculateur.shutdown(); }
}
