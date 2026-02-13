package utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;

public class DataDriven {

    private static final String FILE_PATH = "resources/LoginData.json";

    public static String getUsername(String userKey) throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        JsonNode root = mapper.readTree(new File(FILE_PATH));
        return root.get(userKey).get("username").asText();
    }

    public static String getPassword(String userKey) throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        JsonNode root = mapper.readTree(new File(FILE_PATH));
        return root.get(userKey).get("password").asText();
    }
}
