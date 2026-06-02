import org.junit.jupiter.api.Test;
import static io.restassured.RestAssured.given;

class GeneratedRestAssuredFunctionalTest {
    @Test
    void functionalApiTest1() {
        given()
            .baseUri("http://localhost:59025")
        .when()
            .get("/api/attendance/fetch")
        .then()
            .statusCode(200);
    }

    @Test
    void functionalApiTest2() {
        given()
            .baseUri("http://localhost:59025")
        .when()
            .get("/api/attendance/")
        .then()
            .statusCode(200);
    }

    @Test
    void functionalApiTest3() {
        given()
            .baseUri("http://localhost:59025")
        .when()
            .post("/api/attendance/send-email")
        .then()
            .statusCode(200);
    }

    @Test
    void functionalApiTest4() {
        given()
            .baseUri("http://localhost:59025")
        .when()
            .get("/api/attendance/history")
        .then()
            .statusCode(200);
    }

    @Test
    void functionalApiTest5() {
        given()
            .baseUri("http://localhost:59025")
        .when()
            .get("/api/attendance/send-email-html")
        .then()
            .statusCode(200);
    }

    @Test
    void functionalApiTest6() {
        given()
            .baseUri("http://localhost:59025")
        .when()
            .get("/api/attendance/send-weekly-email-html")
        .then()
            .statusCode(200);
    }

    @Test
    void functionalApiTest7() {
        given()
            .baseUri("http://localhost:59025")
        .when()
            .get("/api/attendance/weekly-preview")
        .then()
            .statusCode(200);
    }
}
