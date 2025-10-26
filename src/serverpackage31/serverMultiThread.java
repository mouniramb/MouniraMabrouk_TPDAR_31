package serverpackage31;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class serverMultiThread {
    private static final int PORT = 1234;
    private static int clientCount = 0;

    public static void main(String[] args) {
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("Serveur en attente sur le port " + PORT);

            while (true) {
                Socket clientSocket = serverSocket.accept();
                clientCount++;
                System.out.println("Nouveau client : " +

                        clientSocket.getRemoteSocketAddress() +
                        " (client n°" + clientCount + ")");

                // utilisation de la classe ClientHandler dans le même package
                client thread = new client(clientSocket, clientCount);
                thread.start();
            }

        } catch (IOException e) {
            System.err.println("Erreur serveur : " + e.getMessage());
        }
    }
}

