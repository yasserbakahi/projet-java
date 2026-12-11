package model;

import java.time.LocalDateTime;

public record Message(long id, long conversationId, long expediteurId, String contenu, LocalDateTime dateEnvoi, boolean lu) {
    public Message { if (contenu == null || contenu.isBlank()) throw new IllegalArgumentException("Le message ne peut pas être vide."); if (dateEnvoi == null) dateEnvoi = LocalDateTime.now(); }
}
