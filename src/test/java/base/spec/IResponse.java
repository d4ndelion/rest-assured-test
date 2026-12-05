package base.spec;

import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.specification.ResponseSpecification;

public interface IResponse {

    default ResponseSpecification responseSpecification() {
        return new ResponseSpecBuilder().build();
    }
}
