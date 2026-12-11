package model;

import enums.StatutCorrespondance;
import java.time.LocalDateTime;

public record Correspondance(long id, long annoncePerdueId, long annonceTrouveeId, double score,
                            StatutCorrespondance statut, LocalDateTime dateCreation) {
    public Correspondance { if (dateCreation == null) dateCreation = LocalDateTime.now(); if (statut == null) statut = StatutCorrespondance.PROPOSEE; }
}
