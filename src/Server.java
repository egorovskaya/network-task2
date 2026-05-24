import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {
    public static void main(String[] args) {
        int port = 8089;
        try (ServerSocket serverSocket = new ServerSocket(port)) {

            while (true) {
                try (Socket clientSocket = serverSocket.accept()) {

                    String clientIP = clientSocket.getInetAddress().getHostAddress();
                    int clientPort = clientSocket.getPort();

                    BufferedReader in = new BufferedReader(
                            new InputStreamReader(clientSocket.getInputStream())
                    );

                    PrintWriter out = new PrintWriter(
                            clientSocket.getOutputStream(), true
                    );


                    out.println("Write your name");
                    String name = in.readLine();
                    System.out.println("Получено от клиента: " + name);

                    out.println("Are you child? (yes/no)");
                    String age = in.readLine();
                    System.out.println("Получено от клиента: " + age);

                    if (age.equals("yes")) {
                        out.println(String.format("Welcome to the kids area, %s ! Let's play!", name));
                    } else {
                        out.println(String.format("Welcome to the adult zone, %s ! Have a good rest, or a good working day!", name));
                    }

                } catch (IOException e) {
                    System.err.println("Ошибка при работе с клиентом " + e.getMessage());
                }
            }
        } catch (IOException e) {
            System.err.println("Не удалось запустить сервер" + e.getMessage());
        }
    }
}
