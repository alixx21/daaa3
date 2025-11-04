package org.example.algorithm;

import org.example.model.*;
import java.util.*;

public class Kruskal {
    public static MSTResult run(Graph graph) {
        long start = System.nanoTime();

        List<Edge> edges = new ArrayList<>(graph.getEdges());
        Collections.sort(edges);

        Map<String, String> parent = new HashMap<>();
        for (String v : graph.getVertices()) parent.put(v, v);

        List<Edge> mst = new ArrayList<>();
        int total = 0, ops = 0;

        for (Edge e : edges) {
            ops++;
            String root1 = find(parent, e.getFrom());
            String root2 = find(parent, e.getTo());

            if (!root1.equals(root2)) {
                mst.add(e);
                total += e.getWeight();
                parent.put(root1, root2);
            }
        }

        long end = System.nanoTime();
        double ms = (end - start) / 1_000_000.0;
        return new MSTResult(mst, total, ops, Math.round(ms * 1000.0) / 1000.0);
    }

    private static String find(Map<String, String> parent, String node) {
        if (!parent.get(node).equals(node))
            parent.put(node, find(parent, parent.get(node)));
        return parent.get(node);
    }
}
