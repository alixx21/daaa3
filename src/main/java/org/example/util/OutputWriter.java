package org.example.util;

import com.google.gson.*;
import java.io.FileWriter;
import java.util.Map;

public class OutputWriter {
    public static void writeJson(Map<String, Object> data, String path) {
        Gson gson = new GsonBuilder()
                .setPrettyPrinting()
                .create();

        String json = gson.toJson(data);

        json = json.replaceAll("\\{\n\\s+\"from\"", "{\"from\"");
        json = json.replaceAll(",\n\\s+\"to\"", ", \"to\"");
        json = json.replaceAll(",\n\\s+\"weight\"", ", \"weight\"");
        json = json.replaceAll("\n\\s+}", "}");

        try (FileWriter writer = new FileWriter(path)) {
            writer.write(json);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
