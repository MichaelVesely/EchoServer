package at.hochschuleburgenland;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class EchoServer {
    static void main() {
        System.out.println("EchoServer Started");
        System.out.println("------------------");

        try (ServerSocket serverSocket = new ServerSocket(2222)) {

            Socket socket = serverSocket.accept();

            System.out.println(socket.getRemoteSocketAddress() + " connected");

            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(socket.getInputStream()));

            PrintWriter printWriter = new PrintWriter(socket.getOutputStream(), true);
            printWriter.println("Hello Client");

            String input;
            while ((input = bufferedReader.readLine()) != null) {
                System.out.println(input);
                printWriter.println("Echo: " + input);
                if (input.equals("Quit")) {
                    break;
                }
            }

        } catch (IOException e)  {
            System.out.println(e.getMessage());
        }


        System.out.println("------------------");
        System.out.println("EchoServer Shutdown");

    }
}
