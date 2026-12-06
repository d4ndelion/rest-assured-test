package base.spec;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.config.LogConfig;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public abstract class BaseSpecification implements IRequest, IResponse {

    @Override
    public RequestSpecification requestSpecification() {
        return new RequestSpecBuilder()
                .setBaseUri("https://fakestoreapi.com")
                .setContentType(ContentType.JSON)
                .setBasePath(basePath())
                .setConfig(RestAssured.config().logConfig(
                        LogConfig.logConfig()
                                .enableLoggingOfRequestAndResponseIfValidationFails(LogDetail.ALL)
                ))
                .build();
    }

    @Override
    public ResponseSpecification responseSpecification() {
        return new ResponseSpecBuilder()
                .expectContentType(ContentType.JSON)
                .setConfig(RestAssured.config().logConfig(
                        LogConfig.logConfig()
                                .enableLoggingOfRequestAndResponseIfValidationFails(LogDetail.ALL)
                ))
                .build();
    }
}
