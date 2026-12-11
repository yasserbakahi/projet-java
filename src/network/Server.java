package network;

import java.io.IOException;
import java.net.ServerSocket;
import java.util.concurrent.*;
import java.util.function.Consumer;

public class Server implements AutoCloseable {
    private final int port;
    private final ExecutorService clients = Executors.newCachedThreadPool();
    private volatile boolean actif;
    private ServerSocket serveur;
    public Server(int port) { this.port = port; }
    public void demarrer(Consumer<String> recepteur) throws IOException {
        serveur = new ServerSocket(port); actif = true;
        System.out.println("Serveur Lost & Found démarré sur le port " + port);
        while (actif) try { clients.submit(new ClientHandler(serveur.accept(), recepteur)); }
        catch (IOException e) { if (actif) throw e; }
    }
    @Override public void close() throws IOException { actif = false; if (serveur != null) serveur.close(); clients.shutdown(); }
}
