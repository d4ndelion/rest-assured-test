package base.spec;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;

public interface IRequest {

    default RequestSpecification requestSpecification() {
        return new RequestSpecBuilder().build();
    }

    default String basePath() {
        return "/";
    }
}
