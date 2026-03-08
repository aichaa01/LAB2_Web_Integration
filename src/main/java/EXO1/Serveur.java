package EXO1;
import java.io.IOException;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Random;

public class Serveur {

    String[] proverbes = {
            "Petit à petit l'oiseau fait son nid",
            "Après la pluie vient le beau temps",
            "Mieux vaut tard que jamais",
            "Qui cherche trouve",
            "Qui vivra verra"
    };

    Random rand = new Random();
    public Serveur() {
        init();
    }

    public void init() {
        try {
            ServerSocket ss = new ServerSocket(9000);
            System.out.println("Serveur de proverbes en marche...");

            while (true) {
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

            int index = rand.nextInt(proverbes.length);
            String proverbe = proverbes[index];

            out.println(proverbe);

            sc.close();

        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    public static void main(String[] args) {
        new Serveur();
    }
}

