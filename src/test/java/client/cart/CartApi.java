package client.cart;

import base.BaseSchema;
import base.spec.BaseApi;

public class CartApi extends CartSpecification implements BaseApi {

    public enum Schema implements BaseSchema {
        CARTS {
            @Override
            public String path() {
                return "schema/json/carts.json";
            }
        },
        CART {
            @Override
            public String path() {
                return "schema/json/cart.json";
            }
        },
        CART_REDUCED {
            @Override
            public String path() {
                return "schema/json/cart_reduced.json";
            }
        }
    }
}
