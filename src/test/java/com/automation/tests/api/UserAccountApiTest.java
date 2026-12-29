package com.automation.tests.api;

import com.automation.framework.models.ApiResponse;
import com.automation.framework.utils.TestDataFactory;
import com.automation.tests.base.BaseApiTest;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

@Epic("REST API Automation")
@Feature("User Account Lifecycle")
public class UserAccountApiTest extends BaseApiTest {

    private static final ObjectMapper MAPPER = new ObjectMapper();

    @Test(groups = {"regression", "api"}, description = "End-to-end API user lifecycle: create -> verifyLogin -> getUser -> delete")
    @Description("Creates a unique user account, verifies login, fetches profile details, and cleans up via DELETE")
    public void verifyFullUserAccountLifecycle() throws Exception {
        String email = TestDataFactory.uniqueEmail();
        String name = TestDataFactory.uniqueName();
        String password = "StrongPassword!123";

        Map<String, String> userFields = Map.ofEntries(
                Map.entry("name", name),
                Map.entry("email", email),
                Map.entry("password", password),
                Map.entry("title", "Mr"),
                Map.entry("birth_date", "15"),
                Map.entry("birth_month", "06"),
                Map.entry("birth_year", "1995"),
                Map.entry("firstname", "QA"),
                Map.entry("lastname", "Automation"),
                Map.entry("company", "TestCorp"),
                Map.entry("address1", "123 Automation St"),
                Map.entry("country", "United States"),
                Map.entry("zipcode", "90210"),
                Map.entry("state", "California"),
                Map.entry("city", "Los Angeles"),
                Map.entry("mobile_number", "5551234567")
        );

        // 1. Create Account
        Response createResp = storeApi.createAccount(userFields);
        assertThat(createResp.statusCode()).isEqualTo(200);
        ApiResponse created = MAPPER.readValue(createResp.asString(), ApiResponse.class);
        assertThat(created.getResponseCode()).isEqualTo(201);
        assertThat(created.getMessage()).containsIgnoringCase("User created!");

        // 2. Verify Login
        Response loginResp = storeApi.verifyLogin(email, password);
        ApiResponse verified = MAPPER.readValue(loginResp.asString(), ApiResponse.class);
        assertThat(verified.getResponseCode()).isEqualTo(200);
        assertThat(verified.getMessage()).containsIgnoringCase("User exists!");

        // 3. Get User Detail by Email
        Response detailResp = storeApi.getUserDetailByEmail(email);
        JsonPath detailJson = JsonPath.from(detailResp.asString());
        assertThat(detailJson.getInt("responseCode")).isEqualTo(200);
        assertThat(detailJson.getString("user.email")).isEqualTo(email);
        assertThat(detailJson.getString("user.name")).isEqualTo(name);

        // 4. Delete Account (Cleanup)
        Response deleteResp = storeApi.deleteAccount(email, password);
        ApiResponse deleted = MAPPER.readValue(deleteResp.asString(), ApiResponse.class);
        assertThat(deleted.getResponseCode()).isEqualTo(200);
        assertThat(deleted.getMessage()).containsIgnoringCase("Account deleted!");
    }
}
