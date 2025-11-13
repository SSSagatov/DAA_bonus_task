package org.example;

import org.example.graph.*;

import java.util.*;

/**
 * Demonstrates building, modifying, and repairing an MST
 * after removing one edge.
 */
public class Main {
    public static void main(String[] args) {
        // Create example graph
        Graph graph = new Graph(6);
        graph.addEdge(0, 1, 4);
        graph.addEdge(0, 2, 3);
        graph.addEdge(1, 2, 1);
        graph.addEdge(1, 3, 2);
        graph.addEdge(2, 3, 4);
        graph.addEdge(3, 4, 2);
        graph.addEdge(4, 5, 6);

        List<Edge> mst = graph.buildMST();
        System.out.println("Original MST Edges:");
        mst.forEach(System.out::println);

        Edge removedEdge = mst.remove(2);
        System.out.println("\nRemoved Edge: " + removedEdge);

        List<List<Integer>> components = graph.getComponents(mst);
        System.out.println("\nComponents After Removal:");
        components.forEach(System.out::println);

        if (components.size() == 2) {
            Edge replacement = graph.findReplacementEdge(components.get(0), components.get(1));

            if (replacement != null) {
                mst.add(replacement);
                System.out.println("\nReplacement Edge Added: " + replacement);
            } else {
                System.out.println("\nNo replacement edge found.");
            }
        } else {
            System.out.println("\nUnexpected component count: " + components.size());
        }

        System.out.println("\nNew MST Edges:");
        mst.forEach(System.out::println);
    }
}
