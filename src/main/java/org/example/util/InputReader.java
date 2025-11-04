package org.example.util;

import com.google.gson.*;
import org.example.model.Edge;
import org.example.model.Graph;

import java.io.InputStreamReader;
import java.util.*;

public class InputReader {
    public static List<Graph> readGraphs(String resourceName) {
        List<Graph> graphs = new ArrayList<>();
        try (InputStreamReader reader = new InputStreamReader(
                InputReader.class.getClassLoader().getResourceAsStream(resourceName))) {

            if (reader == null) {
                throw new RuntimeException("Файл " + resourceName + " не найден!");
            }

            JsonObject root = JsonParser.parseReader(reader).getAsJsonObject();
            JsonArray graphsArray = root.getAsJsonArray("graphs");

            for (JsonElement gElem : graphsArray) {
                JsonObject gObj = gElem.getAsJsonObject();

                List<String> vertices = new ArrayList<>();
                for (JsonElement v : gObj.getAsJsonArray("nodes"))
                    vertices.add(v.getAsString());

                List<Edge> edges = new ArrayList<>();
                for (JsonElement eElem : gObj.getAsJsonArray("edges")) {
                    JsonObject e = eElem.getAsJsonObject();
                    edges.add(new Edge(
                            e.get("from").getAsString(),
                            e.get("to").getAsString(),
                            e.get("weight").getAsInt()
                    ));
                }

                graphs.add(new Graph(vertices, edges));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return graphs;
    }
}
