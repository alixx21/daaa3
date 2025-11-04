package org.example.model;

import java.util.List;

public class Graph {
    private List<String> vertices;
    private List<Edge> edges;

    public Graph(List<String> vertices, List<Edge> edges) {
        this.vertices = vertices;
        this.edges = edges;
    }

    public List<String> getVertices() { return vertices; }
    public List<Edge> getEdges() { return edges; }
}
