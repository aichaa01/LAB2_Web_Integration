package EXO1UDP;
import java.net.*;

public class Sender {

    public static void main(String[] args) throws Exception {

        DatagramSocket socket = new DatagramSocket();

        String message = "bonjour tout le monde";

        byte[] buffer = message.getBytes();

        InetAddress address = InetAddress.getByName("localhost");

        DatagramPacket packet =
                new DatagramPacket(buffer, buffer.length, address, 7676);

        socket.send(packet);

        System.out.println("Message envoyé");

        socket.close();
    }
}
