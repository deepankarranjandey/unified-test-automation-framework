package com.automation.tests.base;

import com.automation.framework.api.endpoints.StoreApiClient;
import com.automation.framework.listeners.TestListener;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;

/**
 * Base class for RestAssured API tests.
 */
@Listeners(TestListener.class)
public abstract class BaseApiTest {

    protected StoreApiClient storeApi;

    @BeforeClass(alwaysRun = true)
    public void setUpApi() {
        storeApi = new StoreApiClient();
    }
}
