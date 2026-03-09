package EXO2UDP;

import java.net.*;
import java.util.Random;

public class Sender {

    public static void main(String[] args) throws Exception {

        String[] proverbes = {
                "Qui ne tente rien n'a rien",
                "Petit à petit l'oiseau fait son nid",
                "Après la pluie le beau temps",
                "Mieux vaut tard que jamais",
                "L'habit ne fait pas le moine",
                "Rome ne s'est pas faite en un jour"
        };

        Random random = new Random();
        String proverbe = proverbes[random.nextInt(proverbes.length)];

        DatagramSocket socket = new DatagramSocket();

        InetAddress address = InetAddress.getByName("localhost");

        byte[] buffer = proverbe.getBytes();

        DatagramPacket packet =
                new DatagramPacket(buffer, buffer.length, address, 7676);

        socket.send(packet);

        System.out.println("Proverbe envoyé : " + proverbe);

        socket.close();
    }
}
