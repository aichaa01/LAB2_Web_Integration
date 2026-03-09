package EXO3;

import java.io.*;
import java.net.*;

public class ChatClient {

    public static void main(String[] args) throws Exception {

        Socket socket = new Socket("localhost", 5000);

        BufferedReader clavier =
                new BufferedReader(new InputStreamReader(System.in));

        BufferedReader in =
                new BufferedReader(new InputStreamReader(socket.getInputStream()));

        PrintWriter out =
                new PrintWriter(socket.getOutputStream(), true);

        System.out.print("Entrez votre pseudo : ");
        String pseudo = clavier.readLine();

        out.println(pseudo);

        Thread recevoir = new Thread(() -> {

            try {

                String msg;

                while ((msg = in.readLine()) != null) {
                    System.out.println(msg);
                }

            } catch (Exception e) {
            }

        });

        recevoir.start();

        String msg;

        while ((msg = clavier.readLine()) != null) {
            out.println(msg);
        }
    }
}
