package org.example.utilities;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.example.pojo.Credentials;

public class TokenManager {

    private static String token;

    private TokenManager() {
    }

    public static String getToken() {

        if (token == null) {
            token = generateToken();
        }

        return token;
    }

    private static String generateToken() {

        Credentials credentials = CredentialsLoader.getCredentials();

        Credentials request = new Credentials(
                credentials.getUsername(),
                credentials.getPassword());

        return RestAssured
                .given()
                .contentType(ContentType.JSON)
                .body(request)
                .post("https://restful-booker.herokuapp.com/auth")
                .then()
                .statusCode(200)
                .extract()
                .path("token");
    }

}