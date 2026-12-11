package dao;

import model.*;

public final class Depot {
    public static final GenericDAO<Utilisateur> utilisateurs = new GenericDAO<>(Utilisateur::id);
    public static final GenericDAO<Annonce> annonces = new GenericDAO<>(Annonce::id);
    public static final GenericDAO<Correspondance> correspondances = new GenericDAO<>(Correspondance::id);
    public static final GenericDAO<Conversation> conversations = new GenericDAO<>(Conversation::id);
    public static final GenericDAO<Message> messages = new GenericDAO<>(Message::id);
    public static final GenericDAO<DemandeRestitution> demandes = new GenericDAO<>(DemandeRestitution::id);
    private Depot() {}
}
