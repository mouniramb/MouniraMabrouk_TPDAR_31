package serverclient31;

import java.io.*;
import java.net.*;
import java.net.Socket;
import java.util.Scanner;
import java.net.InetAddress;

public class client31 {
    private static final int PORT= 1234;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Socket socket = null; // D
        try {

            InetAddress serverIP = InetAddress.getByName("192.168.100.155"); // Remplace par l’IP du serveur


            socket = new Socket();
            socket.connect(new InetSocketAddress(serverIP, PORT));

                BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                PrintWriter out = new PrintWriter(socket.getOutputStream(), true);


            System.out.println(in.readLine());
            String msg;
            while (true) {
                System.out.print(">> ");
                msg = sc.nextLine();
                if (msg.equalsIgnoreCase("quit")) break;
                out.println(msg);
                System.out.println(in.readLine());
            }

        } catch (IOException e) {
            System.err.println("Erreur client : " + e.getMessage());
        }
    }
}


