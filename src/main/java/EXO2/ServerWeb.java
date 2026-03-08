package EXO2;

import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class ServerWeb {

    public ServerWeb() {
        init();
    }

    public void init() {

        try {

            ServerSocket ss = new ServerSocket(8000);
            System.out.println("Serveur Web en marche sur le port 8000...");

            while (true) {

                System.out.println("Attente d'une connexion...");
                Socket sc = ss.accept();

                clientProcess(sc);

            }

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    private void clientProcess(Socket sc) {

        try {

            PrintWriter out = new PrintWriter(sc.getOutputStream(), true);

            String corps = "<HTML><TITLE>Mon serveur</TITLE>Cette page a ete envoyee par mon <B>Serveur</B></HTML>";

            out.println("HTTP/1.0 200 OK\n\n" + corps);
            sc.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public static void main(String[] args) {
        new ServerWeb();
    }

}