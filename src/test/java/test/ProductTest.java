package test;

import base.BaseTest;
import client.product.ProductApi;
import io.restassured.mapper.ObjectMapperType;
import model.ProductDto;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.*;

public class ProductTest implements BaseTest {

    @Override
    public ProductApi api() {
        return new ProductApi();
    }

    @Test
    public void testGetAllProducts() {
        given()
                .spec(api().requestSpecification())
                .when()
                .get()
                .then()
                .spec(api().responseSpecification())
                .statusCode(200)
                .body(matchesJsonSchemaInClasspath(ProductApi.Schema.PRODUCTS.path()));
    }

    @Test
    public void testGetProductById() {
        given()
                .spec(api().requestSpecification())
                .when()
                .get("/{id}", 1)
                .then()
                .spec(api().responseSpecification())
                .statusCode(200)
                .body(matchesJsonSchemaInClasspath(ProductApi.Schema.PRODUCT.path()))
                .body("id", equalTo(1))
                .body("title", not(blankOrNullString()))
                .body("price", greaterThan(0.0f));
    }

    @Test
    public void testCreateProduct() {
        ProductDto product = new ProductDto(
                "Test product",
                13.5,
                "Test description",
                "https://i.pravatar.cc",
                "electronics");

        given()
                .spec(api().requestSpecification())
                .body(product, ObjectMapperType.JACKSON_2)
                .when()
                .post()
                .then()
                .spec(api().responseSpecification())
                .statusCode(201)
                .body(matchesJsonSchemaInClasspath(ProductApi.Schema.PRODUCT.path()));
    }

    @Test
    public void testUpdateProduct() {
        ProductDto product = new ProductDto(
                "Updated product",
                15.0,
                "Updated description",
                "https://i.pravatar.cc",
                "electronics");

        given()
                .spec(api().requestSpecification())
                .body(product, ObjectMapperType.JACKSON_2)
                .when()
                .put("/{id}", 1)
                .then()
                .spec(api().responseSpecification())
                .statusCode(200)
                .body(matchesJsonSchemaInClasspath(ProductApi.Schema.PRODUCT.path()));
    }

    @Test
    public void testDeleteProduct() {
        given()
                .spec(api().requestSpecification())
                .when()
                .delete("/{id}", 1)
                .then()
                .spec(api().responseSpecification())
                .statusCode(200)
                .body(matchesJsonSchemaInClasspath(ProductApi.Schema.PRODUCT.path()));
    }
}
