package multicastTask;

import java.net.DatagramPacket;
import java.net.InetAddress;
import java.net.MulticastSocket;

public class MulticastReceiver {
    public static void main(String[] args) {
        String groupAddr = "230.0.0.1";
        int port = 6789;

        try (MulticastSocket socket = new MulticastSocket(port)) {
            InetAddress group = InetAddress.getByName(groupAddr);
            socket.joinGroup(group);

            System.out.println("Receiver joined group. Waiting for messages...");

            byte[] buffer = new byte[1024];
            while (true) {
                DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
                socket.receive(packet);

                String received = new String(packet.getData(), 0, packet.getLength());
                System.out.println("Received: " + received);

                if (received.equalsIgnoreCase("exit")) break;
            }
            socket.leaveGroup(group);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}