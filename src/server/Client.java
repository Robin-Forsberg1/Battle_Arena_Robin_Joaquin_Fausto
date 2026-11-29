package server;

import java.io.*;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.*;

public class Client {
    private static final String SERVER_ADDRESS = "localhost";
    private static final int PORT = 5000;


    public void saveMatch(String result) {

        try (
                Socket socket = new Socket(SERVER_ADDRESS, PORT);
                BufferedReader input = new BufferedReader(
                        new InputStreamReader(
                                socket.getInputStream(),
                                StandardCharsets.UTF_8));
                PrintWriter output = new PrintWriter(socket.getOutputStream(), true)) {
            output.println("SPARA");
            output.println(result.replace("\n","//"));
            String response = input.readLine();
            if ("OK".equals(response))
                System.out.println("Historiken lyckades spara matchens resultat:\n"+result);
            else System.out.println("Kunde inte spara matchens resultat: " + response);

        } catch (IOException e) {
            System.out.println("Kan inte ansluta till servern: " + e.getMessage());
        }
    }
    public void getMatchHistory() {
        List<String> history = new ArrayList<>();
        try (
                Socket socket = new Socket(SERVER_ADDRESS, PORT);
                BufferedReader input = new BufferedReader(new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8));
                PrintWriter output = new PrintWriter(socket.getOutputStream(), true)) {
            output.println("HISTORIK");

            String countLine = input.readLine();
            int count = Integer.parseInt(countLine);
            for (int i = 0; i < count; i++) {
                String match = input.readLine();
                if (match != null) history.add(match);
            }

            System.out.println("\n~~~MATCHHISTORIK~~~\n");
            if (history.isEmpty()) System.out.println("Inga resultat...\n");
            for (var print : history) {System.out.println(print);}

        } catch (IOException | NumberFormatException e) {
            System.out.println("Kunde inte hämta matchhistoriken: " + e.getMessage());
        }
    }
}
