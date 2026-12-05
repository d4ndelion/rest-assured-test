package test;

import base.BaseTest;
import client.auth.AuthApi;
import io.restassured.mapper.ObjectMapperType;
import model.LoginDto;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

public class AuthTest implements BaseTest {

    @Override
    public AuthApi api() {
        return new AuthApi();
    }

    @Test
    public void testSuccessAuth() {
        LoginDto login = new LoginDto("mor_2314", "83r5^_");

        given().spec(api().requestSpecification())
                .body(login, ObjectMapperType.JACKSON_2)
                .when()
                .post()
                .then()
                .spec(api().responseSpecification())
                .body(matchesJsonSchemaInClasspath(AuthApi.Schema.LOGIN.path()))
                .statusCode(201);

    }
}
