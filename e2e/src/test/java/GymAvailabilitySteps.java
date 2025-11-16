import com.thoughtworks.gauge.Step;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class GymAvailabilitySteps {

    private final String baseUrl = "http://localhost:8080"; // Spring Boot のURL想定
    private HttpResponse<String> lastResponse;

    // --- 簡易アサート（JUnit なしで動かす用） ---
    private void assertEquals(int expected, int actual) {
        if (expected != actual) {
            throw new AssertionError("Expected: " + expected + " but was: " + actual);
        }
    }

    private void assertTrue(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }

    private void assertTrue(boolean condition) {
        assertTrue(condition, "Condition is false");
    }
    // ------------------------------------------------

    @Step("アプリケーションが起動している")
    public void applicationIsRunning() {
        // 今は何もしない。
        // 手動で backend を ./gradlew bootRun で起動しておく前提にしておく。
    }

    @Step("<date> に <sport> の利用可能体育館を検索する")
    public void searchGyms(String date, String sport) throws IOException, InterruptedException {
        String url = String.format("%s/api/gyms/available?date=%s&sport=%s",
                baseUrl, date, sport);

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        lastResponse = client.send(request, HttpResponse.BodyHandlers.ofString());
    }

    @Step("レスポンスのステータスコードが <status> であること")
    public void assertStatusCode(String status) {
        int expected = Integer.parseInt(status);
        assertEquals(expected, lastResponse.statusCode());
    }

    @Step("レスポンスの日付が <date> であること")
    public void assertDate(String date) {
        assertTrue(
                lastResponse.body().contains("\"date\":\"" + date + "\""),
                "date field not found in response: " + lastResponse.body()
        );
    }

    @Step("レスポンスの競技が <sport> であること")
    public void assertSport(String sport) {
        assertTrue(
                lastResponse.body().contains("\"sport\":\"" + sport + "\""),
                "sport field not found in response: " + lastResponse.body()
        );
    }

    @Step("レスポンスの体育館一覧に <gymName> が含まれていること")
    public void assertGymIncluded(String gymName) {
        assertTrue(
                lastResponse.body().contains(gymName),
                "gymName not found in response: " + lastResponse.body()
        );
    }

    @Step("体育館 <gymName> の利用枠に <start> から <end> までの利用可能枠が含まれていること")
    public void assertTimeSlot(String gymName, String start, String end) {
        String body = lastResponse.body();
        assertTrue(body.contains(gymName), "gymName not found in response");
        assertTrue(body.contains("\"startTime\":\"" + start + "\""), "startTime not found");
        assertTrue(body.contains("\"endTime\":\"" + end + "\""), "endTime not found");
        assertTrue(body.contains("\"isAvailable\":true"), "isAvailable=true not found");
    }
}
