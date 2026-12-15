
import java.io.*;
import java.net.*;

public class server {
    public static void main(String[] args) throws Exception {
        ServerSocket ss = new ServerSocket(9876);
        System.out.println("Server started. Waiting for a client...");

        Socket s = ss.accept();
        System.out.println("Client connected!");

        BufferedReader in = new BufferedReader(
            new InputStreamReader(s.getInputStream()));
        PrintWriter out = new PrintWriter(s.getOutputStream(), true);

        String fileName = in.readLine();
        System.out.println("Client requested file: " + fileName);

        File file = new File(fileName);

        if (file.exists() && !file.isDirectory()) {
            BufferedReader fr = new BufferedReader(new FileReader(file));
            out.println("FILE_FOUND");

            String line;
            while ((line = fr.readLine()) != null)
                out.println(line);

            fr.close();
            System.out.println("File sent successfully.");
        } else {
            out.println("FILE_NOT_FOUND");
            System.out.println("Requested file not found.");
        }

        s.close();
        ss.close();
    }
}
