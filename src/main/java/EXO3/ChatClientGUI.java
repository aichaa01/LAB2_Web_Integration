package EXO3;

import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.net.*;

public class ChatClientGUI {

    JFrame frame = new JFrame("Chat Client");

    JTextArea messages = new JTextArea();
    JTextField messageField = new JTextField();
    JButton sendButton = new JButton("Envoyer");

    BufferedReader in;
    PrintWriter out;

    public ChatClientGUI() {

        frame.setSize(400,400);
        frame.setLayout(new BorderLayout());

        messages.setEditable(false);

        frame.add(new JScrollPane(messages), BorderLayout.CENTER);

        JPanel panel = new JPanel(new BorderLayout());

        panel.add(messageField, BorderLayout.CENTER);
        panel.add(sendButton, BorderLayout.EAST);

        frame.add(panel, BorderLayout.SOUTH);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

        sendButton.addActionListener(e -> sendMessage());
        messageField.addActionListener(e -> sendMessage());
    }

    void sendMessage() {

        String msg = messageField.getText();
        out.println(msg);
        messageField.setText("");
    }

    void start() throws Exception {

        Socket socket = new Socket("localhost",5000);

        in = new BufferedReader(
                new InputStreamReader(socket.getInputStream()));

        out = new PrintWriter(socket.getOutputStream(),true);

        String pseudo = JOptionPane.showInputDialog(frame,"Pseudo:");

        out.println(pseudo);

        new Thread(() -> {

            try {

                String msg;

                while((msg = in.readLine()) != null){
                    messages.append(msg + "\n");
                }

            } catch(Exception e){}

        }).start();
    }

    public static void main(String[] args) throws Exception {

        ChatClientGUI client = new ChatClientGUI();
        client.start();
    }
}
