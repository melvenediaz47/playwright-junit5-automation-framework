package utils;

import java.io.File;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

public class TestDataReader {

    private TestDataReader() {
        // Prevent object creation
    }

    public static String getTestData(
            String fileName,
            String section,
            String field) {

        try {

            String filePath =
                    "src/test/resources/testdata/"
                    + fileName + ".json";

            File jsonFile =
                    new File(filePath);

            if (!jsonFile.exists()) {
                    throw new RuntimeException(
                    "Test data file not found: "
                    + filePath);
            }

            ObjectMapper mapper =
                    new ObjectMapper();

            JsonNode rootNode =
                    mapper.readTree(jsonFile);

            JsonNode sectionNode =
                    rootNode.get(section);

                if (sectionNode == null) {

                      throw new RuntimeException(
                         "Section not found: "
                          + section);
                }
            
            JsonNode fieldNode =
                    sectionNode.get(field);

                if (fieldNode == null) {

                      throw new RuntimeException(
                         "Field not found: "
                                + field);
                }
                return fieldNode.asText();


        } catch (Exception e) {

            throw new RuntimeException(
                    "Unable to load test data from file: "
                    + fileName + ".json",
                    e);
        }
        
        
    }
}