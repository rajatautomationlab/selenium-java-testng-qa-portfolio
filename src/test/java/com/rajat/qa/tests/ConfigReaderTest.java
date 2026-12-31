package com.rajat.qa.tests;

import com.rajat.qa.config.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ConfigReaderTest {

    @Test(groups = {"framework", "regression"})
    public void acceptsValidBoolean() {
        withProperty("qa.test.boolean.valid", "TRUE", () ->
                Assert.assertTrue(
                        ConfigReader.getBoolean("qa.test.boolean.valid")));
    }

    @Test(groups = {"framework", "regression"})
    public void rejectsInvalidBoolean() {
        withProperty("qa.test.boolean.invalid", "treu", () -> {
            IllegalArgumentException error = Assert.expectThrows(
                    IllegalArgumentException.class,
                    () -> ConfigReader.getBoolean("qa.test.boolean.invalid"));

            Assert.assertTrue(error.getMessage()
                    .contains("qa.test.boolean.invalid"));
        });
    }

    @Test(groups = {"framework", "regression"})
    public void acceptsValidInteger() {
        withProperty("qa.test.integer.valid", "10", () ->
                Assert.assertEquals(
                        ConfigReader.getInt("qa.test.integer.valid"), 10));
    }

    @Test(groups = {"framework", "regression"})
    public void rejectsInvalidInteger() {
        withProperty("qa.test.integer.invalid", "abc", () -> {
            IllegalArgumentException error = Assert.expectThrows(
                    IllegalArgumentException.class,
                    () -> ConfigReader.getInt("qa.test.integer.invalid"));

            Assert.assertTrue(error.getMessage()
                    .contains("qa.test.integer.invalid"));
        });
    }

    private void withProperty(String key, String value, Runnable action) {
        String previous = System.getProperty(key);

        try {
            System.setProperty(key, value);
            action.run();
        } finally {
            if (previous == null) {
                System.clearProperty(key);
            } else {
                System.setProperty(key, previous);
            }
        }
    }
}