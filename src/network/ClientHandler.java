package network;

import java.io.*;
import java.net.Socket;
import java.util.function.Consumer;

public class ClientHandler implements Runnable {
    private final Socket socket;
    private final Consumer<String> diffuseur;
    public ClientHandler(Socket socket, Consumer<String> diffuseur) { this.socket = socket; this.diffuseur = diffuseur; }
    @Override public void run() {
        try (socket; var entree = new BufferedReader(new InputStreamReader(socket.getInputStream())); var sortie = new PrintWriter(socket.getOutputStream(), true)) {
            sortie.println("Connecté au serveur Lost & Found. Envoyez un message (QUIT pour sortir).");
            String ligne;
            while ((ligne = entree.readLine()) != null && !ligne.equalsIgnoreCase("QUIT")) {
                String message = "Client " + socket.getPort() + ": " + ligne;
                diffuseur.accept(message);
                sortie.println("Message reçu : " + ligne);
            }
        } catch (IOException e) { System.err.println("Connexion client interrompue : " + e.getMessage()); }
    }
}
