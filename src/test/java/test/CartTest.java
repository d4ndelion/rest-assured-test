package test;

import base.BaseTest;
import client.cart.CartApi;
import io.restassured.http.ContentType;
import io.restassured.mapper.ObjectMapperType;
import model.CartDto;
import model.CartProductDto;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.List;

import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.equalTo;

public class CartTest implements BaseTest {

    @Override
    public CartApi api() {
        return new CartApi();
    }

    @Test
    public void testGetAllCarts() {
        given()
                .spec(api().requestSpecification())
                .when()
                .get()
                .then()
                .spec(api().responseSpecification())
                .statusCode(200)
                .body(matchesJsonSchemaInClasspath(CartApi.Schema.CARTS.path()));
    }

    @Test
    public void testGetCartByValidId() {
        given()
                .spec(api().requestSpecification())
                .when()
                .get("/{id}", 1)
                .then()
                .spec(api().responseSpecification())
                .statusCode(200)
                .body(matchesJsonSchemaInClasspath(CartApi.Schema.CART_REDUCED.path()));
    }

    @ParameterizedTest
    @CsvSource(value = {"999999999999999", "-1", "one"})
    public void testGetCartByInvalidId(String invalidId) {
        given()
                .spec(api().requestSpecification())
                .when()
                .get("/{id}", invalidId)
                .then()
                .spec(api().responseSpecification())
                .statusCode(400);
    }

    @Test
    public void testCreateCart() {
        CartDto cart = new CartDto(
                1L,
                List.of(new CartProductDto(
                        1L,
                        "Test product",
                        13.5,
                        "Test description",
                        "electronics",
                        "https://i.pravatar.cc",
                        2)));

        given()
                .spec(api().requestSpecification())
                .body(cart, ObjectMapperType.JACKSON_2)
                .when()
                .post()
                .then()
                .spec(api().responseSpecification())
                .statusCode(201)
                .body(matchesJsonSchemaInClasspath(CartApi.Schema.CART.path()));
    }

    @Test
    public void testCreateCartWithMalformedJsonBody() {
        given()
                .spec(api().requestSpecification())
                .body("{bad json")
                .when()
                .post()
                .then()
                .contentType(ContentType.HTML)
                .statusCode(400);
    }

    @Test
    public void testCreateCartWithScalarJsonBody() {
        given()
                .spec(api().requestSpecification())
                .body("\"not an object\"")
                .when()
                .post()
                .then()
                .contentType(ContentType.HTML)
                .statusCode(400);
    }

    @Test
    public void testUpdateCart() {
        CartDto cart = new CartDto(
                1L,
                List.of(new CartProductDto(
                        1L,
                        "Updated product",
                        15.0,
                        "Updated description",
                        "electronics",
                        "https://i.pravatar.cc",
                        3)));

        given()
                .spec(api().requestSpecification())
                .body(cart, ObjectMapperType.JACKSON_2)
                .when()
                .put("/{id}", 1)
                .then()
                .spec(api().responseSpecification())
                .statusCode(200)
                .body(matchesJsonSchemaInClasspath(CartApi.Schema.CART.path()));
    }

    @ParameterizedTest
    @CsvSource(value = {"one", "abc", "1.5x"})
    public void testUpdateCartWithNonNumericId(String nonNumericId) {
        CartDto cart = new CartDto(
                1L,
                List.of(new CartProductDto(
                        1L,
                        "Updated product",
                        15.0,
                        "Updated description",
                        "electronics",
                        "https://i.pravatar.cc",
                        3)));

        given()
                .spec(api().requestSpecification())
                .body(cart, ObjectMapperType.JACKSON_2)
                .when()
                .put("/{id}", nonNumericId)
                .then()
                .spec(api().responseSpecification())
                .statusCode(400)
                .body("status", equalTo("error"))
                .body("message", equalTo("something went wrong! check your sent data"));
    }

    @Test
    public void testUpdateCartWithMalformedJsonBody() {
        given()
                .spec(api().requestSpecification())
                .body("{bad json")
                .when()
                .put("/{id}", 1)
                .then()
                .contentType(ContentType.HTML)
                .statusCode(400);
    }

    @Test
    public void testUpdateCartWithScalarJsonBody() {
        given()
                .spec(api().requestSpecification())
                .body("\"not an object\"")
                .when()
                .put("/{id}", 1)
                .then()
                .contentType(ContentType.HTML)
                .statusCode(400);
    }

    @Test
    public void testDeleteCart() {
        given()
                .spec(api().requestSpecification())
                .when()
                .delete("/{id}", 1)
                .then()
                .spec(api().responseSpecification())
                .statusCode(200)
                .body(matchesJsonSchemaInClasspath(CartApi.Schema.CART_REDUCED.path()));
    }

    @ParameterizedTest
    @CsvSource(value = {"one", "abc", "1.5x"})
    public void testDeleteCartWithNonNumericId(String nonNumericId) {
        given()
                .spec(api().requestSpecification())
                .when()
                .delete("/{id}", nonNumericId)
                .then()
                .spec(api().responseSpecification())
                .statusCode(400)
                .body("status", equalTo("error"))
                .body("message", equalTo("cart id should be provided"));
    }
}
