package EXO1;
import java.net.Socket;
import java.util.Scanner;

public class Client {

    public static void main(String[] args) throws Exception {

        Socket s = new Socket("localhost",9000);

        Scanner in = new Scanner(s.getInputStream());

        System.out.println("le proverbe du jour est: " + in.nextLine());

        s.close();

    }

}
