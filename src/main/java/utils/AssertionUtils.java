package utils;

import org.testng.Assert;

public class AssertionUtils {

    public static void verifyTrue(boolean condition, String message) {
        Assert.assertTrue(condition, message);
    }
}