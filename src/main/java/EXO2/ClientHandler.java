package EXO2;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.PrintWriter;
import java.net.Socket;

public class ClientHandler extends Thread {

    private Socket socket;

    public ClientHandler(Socket socket) {
        this.socket = socket;
    }

    public void run() {

        try {

            System.out.println("Client traité par le thread : " + Thread.currentThread().getId());

            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

            BufferedReader br = new BufferedReader(new FileReader("page.html"));

            out.println("HTTP/1.0 200 OK");
            out.println();

            String ligne;

            while ((ligne = br.readLine()) != null) {
                out.println(ligne);
            }

            br.close();
            socket.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

}