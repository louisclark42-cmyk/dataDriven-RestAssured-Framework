package org.example.utilities;

import org.yaml.snakeyaml.Yaml;
import java.io.InputStream;
import java.util.*;

public class YamlReader {

    private static final Yaml yaml = new Yaml();

    public static List<Map<String, Object>> readTestData(String fileName) {
        try {
            InputStream inputStream = YamlReader.class.getClassLoader()
                    .getResourceAsStream(fileName);

            
            Map<String, Object> data = yaml.load(inputStream);
            
            if (data == null || data.isEmpty()) {
                return new ArrayList<>();
            }
            
            for (Object value : data.values()) {
                if (value instanceof List) {
                    return (List<Map<String, Object>>) value;
                }
            }
            
            return new ArrayList<>();
            
        } catch (Exception e) {
            throw new RuntimeException("Error reading YAML file: " + fileName, e);
        }
    }

    public static Object[][] readYamlAsDataProvider(String fileName) {
        List<Map<String, Object>> data = readTestData(fileName);
        Object[][] result = new Object[data.size()][1];
        
        for (int i = 0; i < data.size(); i++) {
            result[i][0] = data.get(i);
        }
        
        return result;
    }

    public static <T> T mapToPojo(Map<String, Object> data, Class<T> clazz) {
        try {
            return yaml.loadAs(yaml.dump(data), clazz);
        } catch (Exception e) {
            throw new RuntimeException("Error converting map to " + clazz.getSimpleName(), e);
        }
    }
}
