package at.hochschuleburgenland;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class EchoClient {

    static void main() {

        try (Socket clientSocket = new Socket("localhost", 2222)) {

            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));

            PrintWriter printWriter = new PrintWriter(clientSocket.getOutputStream(), true);

            printWriter.println("Hello World");

            System.out.println(bufferedReader.readLine());

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

}
