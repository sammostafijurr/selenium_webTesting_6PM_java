package Tests;

import org.testng.SkipException;

final class TestCredentials {
    private TestCredentials() {}

    static String require(String variable) {
        String value = System.getenv(variable);
        if (value == null || value.trim().isEmpty()) {
            throw new SkipException("Missing test configuration: " + variable);
        }
        return value;
    }
}
