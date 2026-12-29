package com.automation.tests.api;

import com.automation.framework.models.ProductsResponse;
import com.automation.tests.base.BaseApiTest;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static org.assertj.core.api.Assertions.assertThat;

@Epic("REST API Automation")
@Feature("Products & Brands API")
public class ProductsApiTest extends BaseApiTest {

    private static final ObjectMapper MAPPER = new ObjectMapper();

    @Test(groups = {"smoke", "api"}, description = "GET /productsList returns HTTP 200 and non-empty product catalog")
    @Description("Deserializes the /productsList payload into POJOs and validates product fields")
    public void verifyGetAllProducts() throws Exception {
        Response response = storeApi.getAllProducts();
        assertThat(response.statusCode()).isEqualTo(200);

        ProductsResponse payload = MAPPER.readValue(response.asString(), ProductsResponse.class);
        assertThat(payload.getResponseCode()).isEqualTo(200);
        assertThat(payload.getProducts()).isNotEmpty();
        assertThat(payload.getProducts().get(0).getName()).isNotBlank();
        assertThat(payload.getProducts().get(0).getPrice()).isNotBlank();
    }

    @Test(groups = {"smoke", "api"}, description = "GET /brandsList returns HTTP 200 and brand list")
    @Description("Validates brands endpoint returns expected responseCode and brands array")
    public void verifyGetAllBrands() {
        Response response = storeApi.getAllBrands();
        assertThat(response.statusCode()).isEqualTo(200);

        JsonPath json = JsonPath.from(response.asString());
        assertThat(json.getInt("responseCode")).isEqualTo(200);
        assertThat(json.getList("brands")).isNotEmpty();
    }

    @Test(groups = {"regression", "api"}, description = "POST /searchProduct returns matching products")
    @Description("Searches for 'top' via POST /searchProduct and verifies results are returned")
    public void verifySearchProduct() throws Exception {
        Response response = storeApi.searchProduct("top");
        assertThat(response.statusCode()).isEqualTo(200);

        ProductsResponse payload = MAPPER.readValue(response.asString(), ProductsResponse.class);
        assertThat(payload.getResponseCode()).isEqualTo(200);
        assertThat(payload.getProducts()).isNotEmpty();
    }
}
