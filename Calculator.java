import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;

public class Calculator {
    public static void main(String[] args) throws Exception {

        HttpServer server = HttpServer.create(
            new InetSocketAddress(Integer.getInteger("port", 8080)), 0);

        server.createContext("/", exchange -> {
            String response;
            int status = 200;

            try {
                String query = exchange.getRequestURI().getQuery();
                String[] values = query.split("&");

                int a = Integer.parseInt(values[0].split("=")[1]);
                int b = Integer.parseInt(values[1].split("=")[1]);

                response =
                    "Addition: " + (a + b) + "\n" +
                    "Subtraction: " + (a - b) + "\n" +
                    "Multiplication: " + (a * b) + "\n" +
                    "Division: " + (b != 0 ? String.valueOf(a / b) : "Cannot divide by zero");

            } catch (Exception e) {
                status = 400;
                response = "Please provide numbers using /?a=10&b=5";
            }

            byte[] data = response.getBytes();
            exchange.sendResponseHeaders(status, data.length);
            exchange.getResponseBody().write(data);
            exchange.close();
        });

        server.start();
        System.out.println("Calculator running on port 8080");
    }
}
