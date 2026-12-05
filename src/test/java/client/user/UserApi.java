package client.user;

import base.BaseSchema;
import base.spec.BaseApi;

public class UserApi extends UserSpecification implements BaseApi {

    public enum Schema implements BaseSchema {
        USERS {
            @Override
            public String path() {
                return "schema/json/users.json";
            }
        },
        USER {
            @Override
            public String path() {
                return "schema/json/user.json";
            }
        },
        USER_ID {
            @Override
            public String path() {
                return "schema/json/user_id.json";
            }
        }
    }
}
