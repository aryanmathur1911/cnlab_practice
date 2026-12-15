
import java.io.*;
import java.net.*;

public class Client {
    public static void main(String[] args) throws Exception {
        Socket s = new Socket("localhost", 9876);
        System.out.println("Connected to the server!");

        BufferedReader in = new BufferedReader(
            new InputStreamReader(s.getInputStream()));
        PrintWriter out = new PrintWriter(s.getOutputStream(), true);
        BufferedReader br = new BufferedReader(
            new InputStreamReader(System.in));

        System.out.print("Enter the name of the file to request: ");
        out.println(br.readLine());

        String response = in.readLine();

        if (response.equals("FILE_FOUND")) {
            System.out.println("File found! Receiving content:");

            String line;
            while ((line = in.readLine()) != null)
                System.out.println(line);
        } else {
            System.out.println("File not found on the server.");
        }

        s.close();
    }
}
