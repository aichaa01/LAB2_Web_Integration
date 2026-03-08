package EXO1;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Random;

public class ServeurFile {

    ArrayList<String> proverbes = new ArrayList<>();
    Random rand = new Random();

    public ServeurFile() {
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
                clientProcess(sc);

            }

        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    private void clientProcess(Socket sc) {

        try {

            PrintWriter out = new PrintWriter(sc.getOutputStream(), true);

            int index = rand.nextInt(proverbes.size());
            String proverbe = proverbes.get(index);

            out.println(proverbe);

            sc.close();

        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    public static void main(String[] args) {
        new ServeurFile();
    }

}