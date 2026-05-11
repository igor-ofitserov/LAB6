package logicTask;

import java.io.*;
import java.net.*;

public class UDPClient {
    public static void main(String[] args) {
        String host = "localhost";
        int port = 1502;

        try (DatagramSocket socket = new DatagramSocket()) {
            double[] numbers = {10.5, 99.0, 7.2, 120.1, 33.4};

            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            ObjectOutputStream oos = new ObjectOutputStream(baos);
            oos.writeObject(numbers);
            byte[] data = baos.toByteArray();

            InetAddress address = InetAddress.getByName(host);
            DatagramPacket packet = new DatagramPacket(data, data.length, address, port);
            socket.send(packet);
            System.out.println("Numbers sent.");

            byte[] buffer = new byte[1024];
            DatagramPacket responsePacket = new DatagramPacket(buffer, buffer.length);
            socket.receive(responsePacket);

            String result = new String(responsePacket.getData(), 0, responsePacket.getLength());
            System.out.println("Server response: " + result);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}