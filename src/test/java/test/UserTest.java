package test;

import base.BaseTest;
import client.user.UserApi;
import io.restassured.mapper.ObjectMapperType;
import model.UserDto;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

public class UserTest implements BaseTest {

    @Override
    public UserApi api() {
        return new UserApi();
    }

    @Test
    public void testGetAllUsers() {
        given()
                .spec(api().requestSpecification())
                .when()
                .get()
                .then()
                .spec(api().responseSpecification())
                .statusCode(200)
                .body(matchesJsonSchemaInClasspath(UserApi.Schema.USERS.path()));
    }

    @Test
    public void testGetUserById() {
        given()
                .spec(api().requestSpecification())
                .when()
                .get("/{id}", 1)
                .then()
                .spec(api().responseSpecification())
                .statusCode(200)
                .body(matchesJsonSchemaInClasspath(UserApi.Schema.USER.path()));
    }

    @Test
    public void testCreateUser() {
        UserDto user = new UserDto(
                null,
                "test@test.com",
                "testuser",
                "testpass");

        given()
                .spec(api().requestSpecification())
                .body(user, ObjectMapperType.JACKSON_2)
                .when()
                .post()
                .then()
                .spec(api().responseSpecification())
                .statusCode(201)
                .body(matchesJsonSchemaInClasspath(UserApi.Schema.USER_ID.path()))
                .log();
    }

    @Test
    public void testUpdateUser() {
        UserDto user = new UserDto(
                1L,
                "test@test.com",
                "testuser",
                "testpass");

        given()
                .spec(api().requestSpecification())
                .body(user, ObjectMapperType.JACKSON_2)
                .when()
                .put("/{id}", 1)
                .then()
                .spec(api().responseSpecification())
                .statusCode(200)
                .body(matchesJsonSchemaInClasspath(UserApi.Schema.USER.path()));
    }

    @Test
    public void testDeleteUser() {
        given()
                .spec(api().requestSpecification())
                .when()
                .delete("/{id}", 1)
                .then()
                .spec(api().responseSpecification())
                .statusCode(200)
                .body(matchesJsonSchemaInClasspath(UserApi.Schema.USER.path()));
    }
}
