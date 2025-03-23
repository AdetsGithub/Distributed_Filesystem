import java.net.ServerSocket;

public class Controller {
    public static void main(String[] args) throws Exception {
        int cport = Integer.parseInt(args[0]);
        ServerSocket serverSocket = new ServerSocket(cport);
        while (true) {
            serverSocket.accept().close();
        }
    }
}
