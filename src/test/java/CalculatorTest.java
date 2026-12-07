import org.junit.Test;
import org.junit.BeforeClass;
import static org.junit.Assert.*;
import java.net.URI;
import java.net.http.*;

public class CalculatorTest {

    @BeforeClass
    public static void setup() throws Exception {
        System.setProperty("port", "18081");
        Calculator.main(new String[0]);
    }

    private HttpResponse<String> request(String path)
            throws Exception {
        return HttpClient.newHttpClient().send(
            HttpRequest.newBuilder(
                URI.create("http://localhost:18081/" + path)
            ).build(),
            HttpResponse.BodyHandlers.ofString()
        );
    }

    @Test
    public void testCalculation() throws Exception {
        var response = request("?a=10&b=5");

        assertEquals(200, response.statusCode());
        assertTrue(response.body().contains("Addition: 15"));
        assertTrue(response.body().contains("Subtraction: 5"));
        assertTrue(response.body().contains("Multiplication: 50"));
        assertTrue(response.body().contains("Division: 2"));
    }

    @Test
    public void testDivisionByZero() throws Exception {
        var response = request("?a=10&b=0");
        assertTrue(response.body().contains("Cannot divide by zero"));
    }

    @Test
    public void testInvalidInput() throws Exception {
        assertEquals(400, request("").statusCode());
    }
}
