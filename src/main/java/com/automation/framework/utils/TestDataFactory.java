package com.automation.framework.utils;

import java.util.UUID;

/**
 * Generates unique test data for isolated, repeatable test runs.
 */
public final class TestDataFactory {

    private TestDataFactory() {
    }

    public static String uniqueEmail() {
        String shortId = UUID.randomUUID().toString().substring(0, 8);
        return "qa.auto." + shortId + "@example.com";
    }

    public static String uniqueName() {
        String shortId = UUID.randomUUID().toString().substring(0, 6);
        return "AutoUser_" + shortId;
    }
}
