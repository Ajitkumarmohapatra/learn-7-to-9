package tests;

import org.testng.annotations.DataProvider;

public class DataProviderExample {

    @DataProvider(name = "ajitexample")
    public Object[][] provideLoginData() {
        return new Object[][] {
            { "standard_user", "secret_sauce" },
           
        };
    }
}