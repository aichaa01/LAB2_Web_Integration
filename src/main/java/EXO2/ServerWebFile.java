package EXO2;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class ServerWebFile {

    public ServerWebFile() {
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

            BufferedReader br = new BufferedReader(new FileReader("page.html"));

            out.println("HTTP/1.0 200 OK");
            out.println();
            String ligne;

            while ((ligne = br.readLine()) != null) {
                out.println(ligne);
            }

            br.close();
            sc.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public static void main(String[] args) {
        new ServerWebFile();
    }

}