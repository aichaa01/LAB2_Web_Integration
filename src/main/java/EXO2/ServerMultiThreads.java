package EXO2;

import java.net.ServerSocket;
import java.net.Socket;

public class ServerMultiThreads {

    public ServerMultiThreads() {
        init();
    }

    public void init() {

        try {

            ServerSocket ss = new ServerSocket(8000);
            System.out.println("Serveur Web en marche sur le port 8000...");

            while (true) {

                Socket sc = ss.accept();

                ClientHandler client = new ClientHandler(sc);
                client.start();

            }

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public static void main(String[] args) {
        new ServerMultiThreads();
    }

}