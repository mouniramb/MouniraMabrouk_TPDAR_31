package serverpackage31;

import java.io.*;
import java.net.Socket;

public class client extends Thread {
    private Socket clientSocket;
    private int clientNumber;

    public client(Socket socket, int clientNumber) {
        this.clientSocket = socket;
        this.clientNumber = clientNumber;
    }

    @Override
    public void run() {
        try (
                BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
                PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true);
        ) {
            out.println("Bienvenue, vous êtes le client n°" + clientNumber);

            String message;
            while ((message = in.readLine()) != null) {
                System.out.println("📩 Client " + clientNumber + " dit : " + message);
                out.println("Serveur a reçu : " + message);
            }

        } catch (IOException e) {
            System.err.println("❌ Erreur avec le client n°" + clientNumber + " : " + e.getMessage());
        } finally {
            try {
                clientSocket.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
            System.out.println("💡 Client n°" + clientNumber + " déconnecté.");
        }
    }
}

