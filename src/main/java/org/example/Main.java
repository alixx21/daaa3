package org.example;

import org.example.algorithm.Kruskal;
import org.example.algorithm.Prim;
import org.example.model.Graph;
import org.example.model.MSTResult;
import org.example.util.InputReader;
import org.example.util.OutputWriter;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<Graph> graphs = InputReader.readGraphs("input_example.json");
        List<Map<String, Object>> results = new ArrayList<>();

        int graphId = 1;
        for (Graph graph : graphs) {
            Map<String, Object> graphResult = new LinkedHashMap<>();

            graphResult.put("graph_id", graphId);

            Map<String, Object> stats = new LinkedHashMap<>();
            stats.put("vertices", graph.getVertices().size());
            stats.put("edges", graph.getEdges().size());
            graphResult.put("input_stats", stats);

            MSTResult primResult = Prim.run(graph);
            graphResult.put("prim", primResult.toMap());

            MSTResult kruskalResult = Kruskal.run(graph);
            graphResult.put("kruskal", kruskalResult.toMap());


            results.add(graphResult);
            graphId++;
        }


        Map<String, Object> finalResult = new LinkedHashMap<>();
        finalResult.put("results", results);
        OutputWriter.writeJson(finalResult, "output.json");
    }
}
