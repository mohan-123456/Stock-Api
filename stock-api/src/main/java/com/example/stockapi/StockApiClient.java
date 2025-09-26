import io.restassured.RestAssured;
import io.restassured.response.Response;

public class StockApiClient {
    private static final String BASE_URL = "http://localhost:8080/api/stocks";

    public static void main(String[] args) {
        // Add Stock
        Response postResponse = RestAssured.given()
                .contentType("application/json")
                .body("{\"symbol\":\"MSFT\",\"companyName\":\"Microsoft Corp\",\"price\":310.5}")
                .post(BASE_URL);
        System.out.println("POST Response: " + postResponse.asString());

        // Get All Stocks
        Response getResponse = RestAssured.get(BASE_URL);
        System.out.println("GET Response: " + getResponse.asString());

        // Get Stock by ID
        Response getByIdResponse = RestAssured.get(BASE_URL + "/1");
        System.out.println("GET By ID Response: " + getByIdResponse.asString());

        // Update Stock
        Response updateResponse = RestAssured.given()
                .contentType("application/json")
                .body("{\"symbol\":\"TSLA\",\"companyName\":\"Tesla Inc\",\"price\":750.0}")
                .put(BASE_URL + "/1");
        System.out.println("PUT Response: " + updateResponse.asString());

        // Delete Stock
        Response deleteResponse = RestAssured.delete(BASE_URL + "/1");
        System.out.println("DELETE Response: " + deleteResponse.getStatusCode());
    }
}
