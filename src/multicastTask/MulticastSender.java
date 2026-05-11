package multicastTask;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Scanner;

public class MulticastSender {
    public static void main(String[] args) {
        String groupAddr = "230.0.0.1";
        int port = 6789;

        try (DatagramSocket socket = new DatagramSocket()) {
            InetAddress group = InetAddress.getByName(groupAddr);
            Scanner scanner = new Scanner(System.in);

            System.out.println("Multicast Sender started. Type messages (type 'exit' to quit):");

            while (true) {
                String message = scanner.nextLine();
                if (message.equalsIgnoreCase("exit")) break;

                byte[] buffer = message.getBytes();
                DatagramPacket packet = new DatagramPacket(buffer, buffer.length, group, port);
                socket.send(packet);
                System.out.println("Sent: " + message);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}