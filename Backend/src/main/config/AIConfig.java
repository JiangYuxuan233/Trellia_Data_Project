package config;

public class AIConfig {

    public static final String API_URL =
            System.getenv("AGENTAUS_API_URL");

    public static final String API_KEY =
            System.getenv("AGENTAUS_API_KEY");

    public static final int MAX_COMPLETION_TOKENS = 4096;

    public static final int TIMEOUT_SECONDS = 120;
}
