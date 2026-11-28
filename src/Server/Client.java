package Server;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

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
            output.println("SAVE");
            output.println(result);
            String response = input.readLine();
            if ("OK".equals(response)) {
                System.out.println("Match successfully saved!");
            } else {
                System.out.println("Could not save match: " + response);
            }
        } catch (IOException e) {
            System.out.println("Could not connect to server: " + e.getMessage());
        }
    }
    public List<String> getMatchHistory() {
        List<String> history = new ArrayList<>();
        try (
                Socket socket = new Socket(SERVER_ADDRESS, PORT);
                BufferedReader input = new BufferedReader(new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8));
                PrintWriter output = new PrintWriter(socket.getOutputStream(), true)) {
            output.println("HISTORY");
            String countLine = input.readLine();

            if (countLine == null) {
                return history;
            }

            int count = Integer.parseInt(countLine);

            for (int i = 0; i < count; i++) {
                String match = input.readLine();

                if (match != null) {
                    history.add(match);
                }
            }

        } catch (IOException | NumberFormatException e) {
            System.out.println("Could not retrieve match history: " + e.getMessage());
        }
        return history;
    }
}
