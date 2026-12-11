package network;

import java.io.*;
import java.net.Socket;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) throws IOException {
        String hote = args.length > 0 ? args[0] : "localhost";
        int port = args.length > 1 ? Integer.parseInt(args[1]) : 5050;
        try (Socket socket = new Socket(hote, port); var entree = new BufferedReader(new InputStreamReader(socket.getInputStream())); var sortie = new PrintWriter(socket.getOutputStream(), true); var clavier = new Scanner(System.in)) {
            System.out.println(entree.readLine());
            while (clavier.hasNextLine()) { String ligne = clavier.nextLine(); sortie.println(ligne); if (ligne.equalsIgnoreCase("QUIT")) break; System.out.println(entree.readLine()); }
        }
    }
}
