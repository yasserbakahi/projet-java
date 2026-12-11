package model;

import enums.Role;
import java.time.LocalDateTime;

public record Utilisateur(long id, String nom, String email, String motDePasse, Role role, LocalDateTime dateInscription) {
    public Utilisateur {
        if (nom == null || nom.isBlank() || email == null || email.isBlank() || role == null) throw new IllegalArgumentException("Nom, email et rôle sont obligatoires.");
        if (dateInscription == null) dateInscription = LocalDateTime.now();
    }
}
