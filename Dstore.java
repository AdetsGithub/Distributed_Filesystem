import java.io.*;
import java.net.*;

public class Dstore {
    public static void main(String[] args) throws Exception {
        int port = Integer.parseInt(args[0]);
        int cport = Integer.parseInt(args[1]);
        String folder = args[3];
        new File(folder).mkdirs();

        Socket controller = new Socket("localhost", cport);
        PrintWriter out = new PrintWriter(controller.getOutputStream(), true);
        out.println("JOIN " + port);

        ServerSocket serverSocket = new ServerSocket(port);
        while (true) {
            Socket client = serverSocket.accept();
            BufferedReader in = new BufferedReader(new InputStreamReader(client.getInputStream()));
            String line = in.readLine();
            if (line != null && line.startsWith("STORE")) {
                out.println("STORE_ACK " + line.split(" ")[1]);
            }
            client.close();
        }
    }
}
