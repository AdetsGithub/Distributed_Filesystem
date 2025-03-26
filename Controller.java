import java.io.*;
import java.net.*;
import java.util.*;

public class Controller {
    static ArrayList<Integer> dstorePorts = new ArrayList<>();

    public static void main(String[] args) throws Exception {
        int cport = Integer.parseInt(args[0]);
        ServerSocket serverSocket = new ServerSocket(cport);
        while (true) {
            Socket socket = serverSocket.accept();
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            String line = in.readLine();
            if (line == null) { socket.close(); continue; }
            if (line.startsWith("JOIN")) {
                dstorePorts.add(Integer.parseInt(line.split(" ")[1]));
            } else if (line.startsWith("STORE")) {
                if (dstorePorts.isEmpty()) out.println("ERROR_NOT_ENOUGH_DSTORES");
                else out.println("STORE_TO " + dstorePorts.get(0));
            }
            socket.close();
        }
    }
}
