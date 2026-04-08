package br.unitins.tp1.resource;

import br.unitins.tp1.dto.AuthDTO;
import static io.restassured.RestAssured.given;
import io.restassured.http.ContentType;

public class TokenUtils {

    public static String getAdminToken() {
        AuthDTO dto = new AuthDTO("admin", "123456"); 

        return given()
                .contentType(ContentType.JSON)
                .body(dto)
            .when()
                .post("/auth")
            .then()
                .statusCode(200)
                .extract()
                .path("token");
    }

    public static String getUserToken() {
        AuthDTO dto = new AuthDTO("user", "123456"); 

        return given()
                .contentType(ContentType.JSON)
                .body(dto)
            .when()
                .post("/auth")
            .then()
                .statusCode(200)
                .extract()
                .path("token");
    }
}
