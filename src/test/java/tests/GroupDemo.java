package tests;

import org.testng.annotations.Test;

public class GroupDemo {

    @Test(groups = "smoke")
    public void loginTest() {
        System.out.println("Login Test");
    }
    @Test(groups = "smoke")
    public void homePageTest() {
        System.out.println("Home Page Test");
    }
    @Test(groups = "UAT")
    public void logoutTest() {
        System.out.println("Logout Test");
    }
    @Test(groups = "regression")
    public void paymentTest() {
        System.out.println("Payment Test");
    }
    @Test(groups = "regression")
    public void orderTest() {
        System.out.println("Order Test");
    }
    @Test(groups = "UAT")
    public void profileTest() {
        System.out.println("Profile Test");
    }
}