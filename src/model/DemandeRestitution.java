package model;

import enums.StatutDemande;
import java.time.LocalDateTime;

public record DemandeRestitution(long id, long annonceId, long demandeurId, Long verificateurId,
                                 String descriptionPreuve, StatutDemande statut,
                                 LocalDateTime dateDemande, LocalDateTime dateDecision) {
    public DemandeRestitution { if (descriptionPreuve == null || descriptionPreuve.isBlank()) throw new IllegalArgumentException("Une preuve de propriété est requise."); if (statut == null) statut = StatutDemande.EN_ATTENTE; if (dateDemande == null) dateDemande = LocalDateTime.now(); }
}
