import java.io.*;
import java.net.*;
import java.util.*;

public class Controller {
    static ArrayList<Integer> dstorePorts = new ArrayList<>();
    static Index index = new Index();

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
            } else if (line.startsWith("LIST")) {
                StringBuilder sb = new StringBuilder("LIST");
                for (int i = 0; i < index.fileNames.size(); i++) {
                    if (index.fileStatus.get(i) == Index.STATUS_STORED) sb.append(" ").append(index.fileNames.get(i));
                }
                out.println(sb.toString());
            }
            socket.close();
        }
    }
}
