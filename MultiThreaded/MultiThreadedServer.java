package Project.MultiThreaded;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.function.Consumer;

public class MultiThreadedServer {
    public Consumer<Socket> getConsumer(){
        return (clientSocket)->{
            try{
                PrintWriter toClient = new PrintWriter(clientSocket.getOutputStream());
                toClient.println("Hello from the Server to " + clientSocket.getRemoteSocketAddress());
                toClient.close();
                clientSocket.close();
            }catch (IOException e){
                e.printStackTrace();
            }
        };
    }
    public static void main(String[] args) {
        int port = 8010;
        MultiThreadedServer server = new MultiThreadedServer();
        try
        {
            ServerSocket socket = new ServerSocket(port);
            socket.setSoTimeout(10000);
            System.out.println("Server is running on the port : " + port );
            while (true){
                Socket acceptedConnections = socket.accept();
                Thread thread = new Thread(()->server.getConsumer().accept(acceptedConnections));
                thread.start();

            }
        }catch (Exception e){
            e.printStackTrace();
        }

    }

}
