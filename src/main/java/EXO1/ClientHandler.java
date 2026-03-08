package EXO1;

import java.io.PrintWriter;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Random;

public class ClientHandler extends Thread {

    private Socket socket;
    private ArrayList<String> proverbes;
    private Random rand;

    public ClientHandler(Socket socket, ArrayList<String> proverbes, Random rand) {
        this.socket = socket;
        this.proverbes = proverbes;
        this.rand = rand;
    }

    public void run() {

        try {

            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

            int index = rand.nextInt(proverbes.size());
            String proverbe = proverbes.get(index);

            out.println(proverbe);

            socket.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

}