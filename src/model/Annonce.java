package model;

import enums.*;
import java.time.*;
import java.util.*;

public record Annonce(long id, long proprietaireId, TypeAnnonce type, String titre, String description,
                      String categorie, String lieu, LocalDate dateEvenement, StatutAnnonce statut,
                      LocalDateTime dateCreation, List<Photo> photos) {
    public Annonce {
        if (type == null || titre == null || titre.isBlank() || categorie == null || lieu == null) throw new IllegalArgumentException("Type, titre, catégorie et lieu sont obligatoires.");
        if (statut == null) statut = StatutAnnonce.ACTIVE;
        if (dateCreation == null) dateCreation = LocalDateTime.now();
        photos = photos == null ? List.of() : List.copyOf(photos);
    }
}
