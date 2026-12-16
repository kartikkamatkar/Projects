package Project1.ClientServer;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;

public class Server
{
    public static void main(String[] args) {
        int port = 5050;
        try (ServerSocket serverSocket = new ServerSocket(port)){
            System.out.println("Server Started .. Waiting for Client.. ");
            Socket clientSocket = serverSocket.accept();
            System.out.printf("Client is Connected "+ clientSocket.getInetAddress());
            BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
            PrintWriter out = new PrintWriter(clientSocket.getOutputStream(),true);
            String msg ;
            while((msg = in.readLine()) != null){
                System.out.printf("Client says :"+msg);
                if("exit".equalsIgnoreCase(msg)){
                    out.println("GoodBy..");
                    break;
                }
                out.println("Server Received : "+msg.toUpperCase());
            }
            clientSocket.close();
            System.out.println("Connection closed ...");

        }
        catch (IOException e){
            System.out.println(e.getMessage());
        }
    }
}
