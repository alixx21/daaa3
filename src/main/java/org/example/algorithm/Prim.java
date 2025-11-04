package org.example.algorithm;

import org.example.model.Edge;
import org.example.model.Graph;
import org.example.model.MSTResult;

import java.util.*;

public class Prim {

    public static MSTResult run(Graph graph) {
        long start = System.nanoTime();

        List<String> vertices = graph.getVertices();
        List<Edge> edges = graph.getEdges();

        Map<String, List<Edge>> adj = new HashMap<>();
        for (String v : vertices) adj.put(v, new ArrayList<>());

        for (Edge e : edges) {
            adj.get(e.getFrom()).add(e);
            adj.get(e.getTo()).add(e);
        }

        Set<String> visited = new HashSet<>();
        PriorityQueue<Edge> pq = new PriorityQueue<>(Comparator.comparingInt(Edge::getWeight));

        List<Edge> mst = new ArrayList<>();
        int totalCost = 0;
        int operations = 0;

        String startNode = vertices.get(0);
        visited.add(startNode);
        pq.addAll(adj.get(startNode));

        while (!pq.isEmpty() && visited.size() < vertices.size()) {
            Edge e = pq.poll();
            operations++;

            if (visited.contains(e.getFrom()) && visited.contains(e.getTo()))
                continue;

            mst.add(e);
            totalCost += e.getWeight();

            String newNode = visited.contains(e.getFrom()) ? e.getTo() : e.getFrom();
            visited.add(newNode);

            for (Edge next : adj.get(newNode)) {
                if (!visited.contains(next.getFrom()) || !visited.contains(next.getTo())) {
                    pq.add(next);
                }
            }
        }

        long end = System.nanoTime();
        double ms = (end - start) / 1_000_000.0;

        return new MSTResult(mst, totalCost, operations,
                Math.round(ms * 1000.0) / 1000.0);
    }
}
