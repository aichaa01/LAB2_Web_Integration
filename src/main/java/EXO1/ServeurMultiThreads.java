package EXO1;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Random;

public class ServeurMultiThreads {

    ArrayList<String> proverbes = new ArrayList<>();
    Random rand = new Random();

    public ServeurMultiThreads() {
        chargerProverbes();
        init();
    }

    public void chargerProverbes() {

        try {

            BufferedReader br = new BufferedReader(new FileReader("proverbes.txt"));
            String ligne;

            while((ligne = br.readLine()) != null) {
                proverbes.add(ligne);
            }

            br.close();

        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    public void init() {

        try {

            ServerSocket ss = new ServerSocket(9000);
            System.out.println("Serveur de proverbes en marche...");

            while(true) {

                System.out.println("Serveur en attente d'une connexion...");
                Socket sc = ss.accept();

                ClientHandler client = new ClientHandler(sc, proverbes, rand);
                client.start();

            }

        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    public static void main(String[] args) {
        new ServeurMultiThreads();
    }

}
