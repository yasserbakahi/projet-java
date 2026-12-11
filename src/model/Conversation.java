package model;

import java.time.LocalDateTime;

public record Conversation(long id, long correspondanceId, LocalDateTime dateCreation, boolean active) {
    public Conversation { if (dateCreation == null) dateCreation = LocalDateTime.now(); }
}
