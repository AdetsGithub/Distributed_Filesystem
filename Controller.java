import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;

public class Controller {
    static ArrayList<Integer> dstorePorts = new ArrayList<>();

    public static void main(String[] args) throws Exception {
        int cport = Integer.parseInt(args[0]);
        ServerSocket serverSocket = new ServerSocket(cport);
        while (true) {
            Socket socket = serverSocket.accept();
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            String line = in.readLine();
            if (line != null && line.startsWith("JOIN")) {
                dstorePorts.add(Integer.parseInt(line.split(" ")[1]));
            }
            socket.close();
        }
    }
}
