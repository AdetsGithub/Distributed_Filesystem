import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class Dstore {
    public static void main(String[] args) throws Exception {
        int port = Integer.parseInt(args[0]);
        int cport = Integer.parseInt(args[1]);
        Socket controller = new Socket("localhost", cport);
        PrintWriter out = new PrintWriter(controller.getOutputStream(), true);
        out.println("JOIN " + port);

        ServerSocket serverSocket = new ServerSocket(port);
        while (true) {
            serverSocket.accept().close();
        }
    }
}
