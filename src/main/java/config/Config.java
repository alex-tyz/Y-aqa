package config;
import io.github.cdimascio.dotenv.Dotenv;



public class Config {
    private static final Dotenv dotenv = Dotenv.load();
    public static final String  baseurl = "https://cloud-api.yandex.net/v1/disk";
    public static final  String token = resolve("YANDEX_TOKEN");

    private Config() {}
    private static String resolve(String key) {
        String value = dotenv.get(key, System.getenv(key));
        if (value == null || value.isBlank()) {
            throw new IllegalStateException("Переменная окружения не задана: " + key);
        }
        return value;
    }
}
