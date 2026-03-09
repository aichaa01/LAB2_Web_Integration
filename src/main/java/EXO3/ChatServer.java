package EXO3;
import java.io.*;
import java.net.*;
import java.util.*;

public class ChatServer {

    static Vector<ClientHandler> clients = new Vector<>();

    public static void main(String[] args) throws Exception {

        ServerSocket server = new ServerSocket(5000);
        System.out.println("Serveur lancé sur le port 5000...");

        while (true) {

            Socket socket = server.accept();
            System.out.println("Nouveau client connecté");

            ClientHandler client = new ClientHandler(socket);
            clients.add(client);
            client.start();
        }
    }

    static class ClientHandler extends Thread {

        Socket socket;
        BufferedReader in;
        PrintWriter out;
        String pseudo;

        public ClientHandler(Socket socket) {
            this.socket = socket;
        }

        public void run() {

            try {

                in = new BufferedReader(
                        new InputStreamReader(socket.getInputStream()));

                out = new PrintWriter(socket.getOutputStream(), true);

                pseudo = in.readLine();

                broadcast(">> " + pseudo + " a rejoint le chat");

                String msg;

                while ((msg = in.readLine()) != null) {

                    broadcast(pseudo + " : " + msg);
                }

            } catch (Exception e) {
                System.out.println(pseudo + " déconnecté");
            }
        }

        void broadcast(String message) {

            for (ClientHandler client : clients) {
                client.out.println(message);
            }
        }
    }
}