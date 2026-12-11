package model;

import java.time.LocalDateTime;

public record Photo(long id, String nomFichier, String cheminFichier, String typeMime, LocalDateTime dateAjout) {
    public Photo { if (dateAjout == null) dateAjout = LocalDateTime.now(); }
}
