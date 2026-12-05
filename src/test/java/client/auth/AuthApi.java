package client.auth;

import base.BaseSchema;
import base.spec.BaseApi;

public class AuthApi extends AuthSpecification implements BaseApi {

    public enum Schema implements BaseSchema {
        LOGIN {
            @Override
            public String path() {
                return "schema/json/login.json";
            }
        }
    }
}
