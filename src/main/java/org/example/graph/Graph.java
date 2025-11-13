package org.example.graph;

import java.util.*;

public class Graph {
    private final int vertices;
    private final List<Edge> allEdges;

    public Graph(int vertices) {
        this.vertices = vertices;
        this.allEdges = new ArrayList<>();
    }

    public void addEdge(int src, int dest, int weight) {
        allEdges.add(new Edge(src, dest, weight));
    }

    /** Builds MST using Kruskal’s algorithm */
    public List<Edge> buildMST() {
        List<Edge> sortedEdges = new ArrayList<>(allEdges);
        Collections.sort(sortedEdges);
        DisjointSet ds = new DisjointSet(vertices);

        List<Edge> mst = new ArrayList<>();
        for (Edge edge : sortedEdges) {
            int root1 = ds.find(edge.getSrc());
            int root2 = ds.find(edge.getDest());
            if (root1 != root2) {
                mst.add(edge);
                ds.union(root1, root2);
            }
        }
        return mst;
    }

    /** Builds adjacency list from list of edges */
    private Map<Integer, List<Integer>> buildAdjacency(List<Edge> edges) {
        Map<Integer, List<Integer>> adj = new HashMap<>();
        for (Edge e : edges) {
            adj.computeIfAbsent(e.getSrc(), k -> new ArrayList<>()).add(e.getDest());
            adj.computeIfAbsent(e.getDest(), k -> new ArrayList<>()).add(e.getSrc());
        }
        return adj;
    }

    /** Returns list of components (each as list of vertex indices) after an edge removal */
    public List<List<Integer>> getComponents(List<Edge> edgesAfterRemoval) {
        Map<Integer, List<Integer>> adj = buildAdjacency(edgesAfterRemoval);
        boolean[] visited = new boolean[vertices];
        List<List<Integer>> components = new ArrayList<>();

        for (int i = 0; i < vertices; i++) {
            if (!visited[i]) {
                List<Integer> comp = new ArrayList<>();
                dfs(i, adj, visited, comp);
                components.add(comp);
            }
        }
        return components;
    }

    private void dfs(int node, Map<Integer, List<Integer>> adj, boolean[] visited, List<Integer> comp) {
        visited[node] = true;
        comp.add(node);
        for (int next : adj.getOrDefault(node, Collections.emptyList())) {
            if (!visited[next]) {
                dfs(next, adj, visited, comp);
            }
        }
    }

    /** Finds best replacement edge between two components */
    public Edge findReplacementEdge(List<Integer> compA, List<Integer> compB) {
        Edge best = null;
        int minWeight = Integer.MAX_VALUE;

        for (Edge e : allEdges) {
            boolean connects = (compA.contains(e.getSrc()) && compB.contains(e.getDest()))
                    || (compA.contains(e.getDest()) && compB.contains(e.getSrc()));

            if (connects && e.getWeight() < minWeight) {
                minWeight = e.getWeight();
                best = e;
            }
        }
        return best;
    }
}
