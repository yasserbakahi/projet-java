package dao;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.*;

public class GenericDAO<T> {
    private final Map<Long,T> donnees = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong(1);
    private final ToLongFunction<T> identifiant;
    public GenericDAO(ToLongFunction<T> identifiant) { this.identifiant = identifiant; }
    public T sauvegarder(T objet) { donnees.put(identifiant.applyAsLong(objet), objet); sequence.updateAndGet(n -> Math.max(n, identifiant.applyAsLong(objet) + 1)); return objet; }
    public long nouvelId() { return sequence.getAndIncrement(); }
    public Optional<T> trouverParId(long id) { return Optional.ofNullable(donnees.get(id)); }
    public List<T> trouverTout() { return donnees.values().stream().toList(); }
    public List<T> rechercher(Predicate<T> filtre) { return donnees.values().stream().filter(filtre).toList(); }
    public boolean supprimer(long id) { return donnees.remove(id) != null; }
}
