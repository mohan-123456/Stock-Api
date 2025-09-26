import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class StockApiTest {

    @BeforeAll
    public static void setup() {
        RestAssured.baseURI = "http://localhost:8080/api/stocks";
    }

    @Test
    public void testAddStock() {
        given()
            .contentType(ContentType.JSON)
            .body("{\"symbol\":\"AAPL\",\"companyName\":\"Apple Inc\",\"price\":150.0}")
        .when()
            .post()
        .then()
            .statusCode(200)
            .body("symbol", equalTo("AAPL"))
            .body("companyName", equalTo("Apple Inc"))
            .body("price", equalTo(150.0f));
    }

    @Test
    public void testGetAllStocks() {
        when()
            .get()
        .then()
            .statusCode(200)
            .body("size()", greaterThanOrEqualTo(0));
    }

    @Test
    public void testGetStockById() {
        given()
            .pathParam("id", 1)
        .when()
            .get("/{id}")
        .then()
            .statusCode(anyOf(is(200), is(404)));
    }

    @Test
    public void testUpdateStock() {
        given()
            .contentType(ContentType.JSON)
            .body("{\"symbol\":\"GOOGL\",\"companyName\":\"Alphabet Inc\",\"price\":2800.0}")
            .pathParam("id", 1)
        .when()
            .put("/{id}")
        .then()
            .statusCode(anyOf(is(200), is(404)));
    }

    @Test
    public void testDeleteStock() {
        given()
            .pathParam("id", 1)
        .when()
            .delete("/{id}")
        .then()
            .statusCode(anyOf(is(200), is(204), is(404)));
    }
}
