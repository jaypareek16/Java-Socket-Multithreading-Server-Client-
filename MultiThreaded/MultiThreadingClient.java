package Project.MultiThreaded;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.InetAddress;
import java.net.Socket;

public class MultiThreadingClient {
    public Runnable getRunnable(){
        return ()-> {
            int port = 8010;
            try {
                InetAddress address = InetAddress.getByName("localhost");
                Socket socket = new Socket(address,port);
                try {
                    PrintWriter toServer = new PrintWriter(socket.getOutputStream());
                    BufferedReader fromServer = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                    toServer.println("Hello from the Client + " + socket.getLocalSocketAddress());
                    String line = fromServer.readLine();
                    System.out.println("Response from the Server : "+ line);
                }catch(IOException e){
                    e.printStackTrace();
                }

            }catch (IOException e){
                e.printStackTrace();
            }


        };
    }
    public static void main(String[] args) {
        MultiThreadingClient client = new MultiThreadingClient();
        for (int i=0;i<100;i++){
            try{
                Thread thread = new Thread(client.getRunnable());
                thread.start();
            }catch (Exception e){
                e.printStackTrace();
            }
        }

    }

}
