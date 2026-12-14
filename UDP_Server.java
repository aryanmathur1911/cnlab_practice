
import java.net.*;
import java.io.*;

public class UDP_Server {
    public static void main(String[] args) throws Exception {

        DatagramSocket socket = new DatagramSocket(9876);
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        byte[] buffer = new byte[1024]; //for recieving from client
        System.out.println("Server started. Waiting for client messages...");

        while (true) {
            DatagramPacket receive = new DatagramPacket(buffer, buffer.length);
            socket.receive(receive);

            String msg = new String(receive.getData(), 0, receive.getLength());
            System.out.println("Client: " + msg);

            System.out.print("Server: ");
            String reply = br.readLine();

            byte[] data = reply.getBytes(); //send to client
            socket.send(new DatagramPacket(data, data.length,
                    receive.getAddress(), receive.getPort()));

            if (reply.equalsIgnoreCase("exit")) {
                System.out.println("Server exited.");
                break;
            }
        }

        socket.close();
    }
}
