package utils;

import java.net.HttpURLConnection;
import java.net.URI;
import java.time.Duration;
import java.util.List;

public class TestConfig {

    public static final String BASE_URL = resolveBaseUrl();
    public static final String API_BASE_URL = resolveApiBaseUrl();

    public static final String TESTDATA_PATH =
            System.getProperty("user.dir") + "/testdata/TestData.xlsx";

    public static final String SCREENSHOT_PATH =
            System.getProperty("user.dir") + "/screenshots/";

    public static final String REPORT_PATH =
            System.getProperty("user.dir") + "/reports/";

    public static final String LOGS_PATH =
            System.getProperty("user.dir") + "/logs/";

    public static final long IMPLICIT_WAIT = 2;
    public static final long EXPLICIT_WAIT = 20;
    public static final long PAGE_LOAD_TIMEOUT = 40;
    public static final Duration ACTION_DELAY = Duration.ofMillis(resolveActionDelayMs());
    public static final Duration MENU_DWELL_TIME = Duration.ofSeconds(3);

    public static final String TEST_USER_EMAIL = "ankitalokhande1683@gmail.com";
    public static final String TEST_USER_PASSWORD = "ankita123";
    public static final String TEST_USER_NAME = "Ankita Lokhande";

    public static final String BROWSER_TYPE =
            System.getProperty("browser", System.getenv().getOrDefault("BROWSER", "CHROME"));

    public static final boolean HEADLESS_MODE =
            Boolean.parseBoolean(System.getProperty("headless", System.getenv().getOrDefault("HEADLESS", "false")));

    public static final boolean MAXIMIZE_WINDOW = true;

    public static final String LOGIN_DATA_SHEET = "LoginData";

    private static String resolveBaseUrl() {
        String configured = firstNonBlank(
                System.getProperty("baseUrl"),
                System.getenv("FITFORGE_BASE_URL")
        );

        if (configured != null) {
            return trimTrailingSlash(configured);
        }

        List<String> candidates = List.of(
                "http://127.0.0.1:8080",
                "http://localhost:8080",
            "http://127.0.0.1:5173",
            "http://localhost:5173",
                "http://127.0.0.1:4173",
                "http://localhost:4173",
                "http://127.0.0.1:3000",
                "http://localhost:3000"
        );

        return candidates.stream()
                .filter(TestConfig::isReactApp)
                .findFirst()
                .map(TestConfig::trimTrailingSlash)
                .orElse("http://localhost:8080");
    }

    private static String resolveApiBaseUrl() {
        String configured = firstNonBlank(
                System.getProperty("apiBaseUrl"),
                System.getenv("FITFORGE_API_BASE_URL")
        );

        if (configured != null && isApiHealthy(configured)) {
            return trimTrailingSlash(configured);
        }

        List<String> candidates = List.of(
                "http://localhost:3000/api",
                "http://127.0.0.1:3000/api",
                "http://localhost:8080/api",
                "http://127.0.0.1:8080/api"
        );

        return candidates.stream()
                .filter(TestConfig::isApiHealthy)
                .findFirst()
                .map(TestConfig::trimTrailingSlash)
                .orElse("http://localhost:3000/api");
    }

    private static boolean isReactApp(String url) {
        try {
            HttpURLConnection connection =
                    (HttpURLConnection) URI.create(trimTrailingSlash(url) + "/").toURL().openConnection();
            connection.setConnectTimeout(1000);
            connection.setReadTimeout(1500);
            connection.setRequestMethod("GET");
            int status = connection.getResponseCode();
            String body = new String(connection.getInputStream().readAllBytes());
            return status == 200 && body.contains("id=\"root\"") && body.toLowerCase().contains("fitforge");
        } catch (Exception ignored) {
            return false;
        }
    }

    private static boolean isApiHealthy(String apiUrl) {
        try {
            HttpURLConnection connection =
                    (HttpURLConnection) URI.create(trimTrailingSlash(apiUrl) + "/health").toURL().openConnection();
            connection.setConnectTimeout(1000);
            connection.setReadTimeout(1500);
            connection.setRequestMethod("GET");
            int status = connection.getResponseCode();
            String body = new String(connection.getInputStream().readAllBytes());
            return status == 200 && body.contains("FitForge API");
        } catch (Exception ignored) {
            return false;
        }
    }

    private static String trimTrailingSlash(String value) {
        return value.endsWith("/") ? value.substring(0, value.length() - 1) : value;
    }

    private static String firstNonBlank(String... values) {
        for (String value : values) {
            if (value != null && !value.isBlank()) {
                return value;
            }
        }
        return null;
    }

    private static long resolveActionDelayMs() {
        String configured = firstNonBlank(
                System.getProperty("actionDelayMs"),
                System.getenv("SELENIUM_ACTION_DELAY_MS")
        );

        if (configured == null) {
            return 800;
        }

        try {
            return Math.max(0, Long.parseLong(configured));
        } catch (NumberFormatException ignored) {
            return 800;
        }
    }
}
