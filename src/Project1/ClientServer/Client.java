package Project1.ClientServer;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) {
        String serverAddress = "127.0.0.1";
        int port = 5050;
        try(Socket socket = new Socket(serverAddress,port);
            Scanner s =  new Scanner(System.in)){
            System.out.println("Connected to server at "+serverAddress+" :port "+port);
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(),true);
            while(true){
                System.out.println("Enter message (for exit ) type exit");
                String msg = s.nextLine();
                out.println(msg);
                String serverResponse = in.readLine();
                System.out.println(serverResponse);
                if("exit".equalsIgnoreCase(msg)){
                    break;
                }
            }
        }
        catch (IOException e)
        {
            System.err.println("Could not connected to Server "+e.getMessage());
        }
    }
}
