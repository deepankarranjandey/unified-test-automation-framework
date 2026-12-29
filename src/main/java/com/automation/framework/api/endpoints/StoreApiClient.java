package com.automation.framework.api.endpoints;

import com.automation.framework.api.ApiClient;
import io.restassured.response.Response;

import java.util.Map;

import static io.restassured.RestAssured.given;

/**
 * Typed RestAssured client for AutomationExercise store & user account REST endpoints.
 */
public class StoreApiClient {

    public Response getAllProducts() {
        return given()
                .spec(ApiClient.defaultSpec())
                .when()
                .get("/productsList")
                .then()
                .extract()
                .response();
    }

    public Response getAllBrands() {
        return given()
                .spec(ApiClient.defaultSpec())
                .when()
                .get("/brandsList")
                .then()
                .extract()
                .response();
    }

    public Response searchProduct(String searchTerm) {
        return given()
                .spec(ApiClient.defaultSpec())
                .formParam("search_product", searchTerm)
                .when()
                .post("/searchProduct")
                .then()
                .extract()
                .response();
    }

    public Response verifyLogin(String email, String password) {
        return given()
                .spec(ApiClient.defaultSpec())
                .formParam("email", email)
                .formParam("password", password)
                .when()
                .post("/verifyLogin")
                .then()
                .extract()
                .response();
    }

    public Response createAccount(Map<String, String> userFields) {
        return given()
                .spec(ApiClient.defaultSpec())
                .formParams(userFields)
                .when()
                .post("/createAccount")
                .then()
                .extract()
                .response();
    }

    public Response getUserDetailByEmail(String email) {
        return given()
                .spec(ApiClient.defaultSpec())
                .queryParam("email", email)
                .when()
                .get("/getUserDetailByEmail")
                .then()
                .extract()
                .response();
    }

    public Response deleteAccount(String email, String password) {
        return given()
                .spec(ApiClient.defaultSpec())
                .formParam("email", email)
                .formParam("password", password)
                .when()
                .delete("/deleteAccount")
                .then()
                .extract()
                .response();
    }
}
