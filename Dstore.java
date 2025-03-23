import java.net.ServerSocket;

public class Dstore {
    public static void main(String[] args) throws Exception {
        int port = Integer.parseInt(args[0]);
        ServerSocket serverSocket = new ServerSocket(port);
        while (true) {
            serverSocket.accept().close();
        }
    }
}
