package EXO2UDP;
import java.net.*;

public class Receiver {

    public static void main(String[] args) throws Exception {

        int port = 7676;
        DatagramSocket socket = new DatagramSocket(port);

        byte[] buffer = new byte[1024];

        System.out.println("Receiver en écoute sur le port " + port);

        while (true) {

            DatagramPacket packet = new DatagramPacket(buffer, buffer.length);

            socket.receive(packet);

            String message = new String(packet.getData(), 0, packet.getLength());

            System.out.println("Proverbe reçu : " + message);
        }
    }
}