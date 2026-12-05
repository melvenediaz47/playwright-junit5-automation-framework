package utils;

import java.io.File;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

public class LocatorReader {

    private LocatorReader() {
        // Prevent object creation
    }

    public static String getLocator(
            String pageName,
            String locatorName) {

        try {

            String filePath =
                    "src/test/resources/locators/"
                    + pageName + ".json";

            File jsonFile =
                    new File(filePath);

            if (!jsonFile.exists()) {
                    throw new RuntimeException(
                    "File not found: "
                    + filePath);
            }

            ObjectMapper mapper =
                    new ObjectMapper();

            JsonNode rootNode =
                    mapper.readTree(jsonFile);

            JsonNode locatorNode =
                    rootNode.get(locatorName);

                if (locatorNode == null) {

                      throw new RuntimeException(
                         "Locator not found: "
                         + locatorName
                          + " in "
                           + pageName
                          + ".json");
}
                return locatorNode.asText();

        } catch (Exception e) {

            throw new RuntimeException(
                    "Unable to load locator: "
                    + locatorName,
                    e);
        }
    }
}