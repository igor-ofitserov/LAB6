package logicTask;

import java.io.*;
import java.net.*;

public class UDPServer {
    public static void main(String[] args) {
        int port = 1502;
        try (DatagramSocket socket = new DatagramSocket(port)) {
            System.out.println("UDP Logic Server started on port " + port);
            byte[] buffer = new byte[2048];

            while (true) {
                DatagramPacket requestPacket = new DatagramPacket(buffer, buffer.length);
                socket.receive(requestPacket);

                ObjectInputStream ois = new ObjectInputStream(new ByteArrayInputStream(requestPacket.getData()));
                double[] data = (double[]) ois.readObject();

                ProcessingStrategy strategy = new MaxSearchStrategy();
                String result = strategy.process(data);

                byte[] resBuffer = result.getBytes();
                DatagramPacket responsePacket = new DatagramPacket(resBuffer, resBuffer.length,
                        requestPacket.getAddress(), requestPacket.getPort());
                socket.send(responsePacket);
                System.out.println("Processed request. Result: " + result);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}