package client.product;

import base.BaseSchema;
import base.spec.BaseApi;

public class ProductApi extends ProductSpecification implements BaseApi {

    public enum Schema implements BaseSchema {
        PRODUCTS {
            @Override
            public String path() {
                return "schema/json/products.json";
            }
        },
        PRODUCT {
            @Override
            public String path() {
                return "schema/json/product.json";
            }
        }
    }
}
