import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class Client {
    public static void main(String[] args) {
        String serverIP = "netology.homework";

        int serverPort = 8089;

        try (Socket socket = new Socket(serverIP, serverPort)) {

            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));

            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

            String greeting = in.readLine();
            System.out.println("Сервер: " + greeting);

            String name = "Студент Нетологии";
            out.println(name);
            System.out.println("Отправили имя: " + name);

            String response = in.readLine();
            System.out.println("Сервер: " + response);

            String age = "no";
            out.println(age);
            System.out.println("Отправили: " + age);

            String message = in.readLine();
            System.out.println("Сервер: " + message);
        } catch (IOException e) {
            System.out.println("Ошибка подключения " + e.getMessage());
        }
    }
}
