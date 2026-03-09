package EXO1UDP;
import java.net.*;
import java.util.*;

public class SenderV2 {

    public static void main(String[] args) throws Exception {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Entrer le port du receiver : ");
        int port = scanner.nextInt();

        String[] proverbes = {

                "Qui ne tente rien n'a rien",
                "Petit à petit l'oiseau fait son nid",
                "L'habit ne fait pas le moine",
                "Après la pluie le beau temps",
                "Mieux vaut tard que jamais"
        };

        Random random = new Random();

        String message = proverbes[random.nextInt(proverbes.length)];

        DatagramSocket socket = new DatagramSocket();

        byte[] buffer = message.getBytes();

        InetAddress address = InetAddress.getByName("localhost");

        DatagramPacket packet =
                new DatagramPacket(buffer, buffer.length, address, port);

        socket.send(packet);

        System.out.println("Proverbe envoyé : " + message);

        socket.close();
    }
}
