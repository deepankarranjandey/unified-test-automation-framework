package com.automation.framework.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class ProductsResponse {
    private int responseCode;
    private List<Product> products;

    public int getResponseCode() {
        return responseCode;
    }

    public List<Product> getProducts() {
        return products;
    }
}
