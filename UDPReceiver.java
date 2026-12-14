
import java.net.*;
import java.io.*;

public class UDPReceiver {
    public static void main(String[] args) throws Exception {
        DatagramSocket socket = new DatagramSocket();
        InetAddress address = InetAddress.getByName("localhost");
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        byte[] buffer = new byte[1024];

        while (true) {
            System.out.print("Client: ");
            String msg = br.readLine();

            byte[] data = msg.getBytes();
            socket.send(new DatagramPacket(data, data.length, address, 9876));

            DatagramPacket receive = new DatagramPacket(buffer, buffer.length);
            socket.receive(receive);

            String reply = new String(receive.getData(), 0, receive.getLength());
            System.out.println("Server: " + reply);

            if (msg.equalsIgnoreCase("exit") || reply.equalsIgnoreCase("exit")) {
                System.out.println("Client exited.");
                break;
            }
        }
        socket.close();
    }
}
