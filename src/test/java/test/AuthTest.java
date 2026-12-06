package test;

import base.BaseTest;
import client.auth.AuthApi;
import io.restassured.http.ContentType;
import io.restassured.mapper.ObjectMapperType;
import model.LoginDto;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.blankOrNullString;
import static org.hamcrest.Matchers.not;

public class AuthTest implements BaseTest {

    @Override
    public AuthApi api() {
        return new AuthApi();
    }

    @Test
    public void testSuccessAuth() {
        LoginDto creds = new LoginDto("mor_2314", "83r5^_");

        given().spec(api().requestSpecification())
                .body(creds, ObjectMapperType.JACKSON_2)
                .when()
                .post()
                .then()
                .spec(api().responseSpecification())
                .body(matchesJsonSchemaInClasspath(AuthApi.Schema.LOGIN.path()))
                .body("token", not(blankOrNullString()))
                .statusCode(201);
    }

    @ParameterizedTest
    @CsvSource({"mor_2314,asd",
            "asd,83r5^_",
            ",",
            "mor_2314,",
            ",83r5^_"})
    public void testInvalidAuth(String login, String password) {
        LoginDto creds = new LoginDto(login, password);

        given().spec(api().requestSpecification())
                .body(creds, ObjectMapperType.JACKSON_2)
                .when()
                .post()
                .then()
                .spec(api().responseSpecification().contentType(ContentType.HTML))
                .statusCode(400);
    }
}
