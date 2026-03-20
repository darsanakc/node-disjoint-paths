package com.kom.graph;

import java.util.*;

/**
 * Represents an undirected graph using adjacency list representation.
 * Node IDs are Strings (e.g., "n0", "n1", etc. from DOT files).
 */
public class Graph {
    private final Set<String> nodes = new HashSet<>();
    private final Map<String, List<String>> adjacency = new HashMap<>();

    /**
     * Adds a node to the graph if it doesn't already exist.
     */
    public void addNode(String id) {
        if (!nodes.contains(id)) {
            nodes.add(id);
            adjacency.put(id, new ArrayList<>());
        }
    }

    /**
     * Adds an undirected edge between two nodes.
     * Automatically adds nodes if they don't exist.
     */
    public void addEdge(String u, String v) {
        addNode(u);
        addNode(v);
        // Avoid duplicate edges in adjacency list
        if (!adjacency.get(u).contains(v)) {
            adjacency.get(u).add(v);
        }
        if (!adjacency.get(v).contains(u)) {
            adjacency.get(v).add(u);
        }
    }

    /**
     * Returns all nodes in the graph (unmodifiable view).
     */
    public Set<String> getNodes() {
        return Collections.unmodifiableSet(nodes);
    }

    /**
     * Returns neighbors of a given node (unmodifiable view).
     */
    public List<String> getNeighbors(String node) {
        return Collections.unmodifiableList(
                adjacency.getOrDefault(node, new ArrayList<>())
        );
    }

    /**
     * Returns the number of nodes in the graph.
     */
    public int size() {
        return nodes.size();
    }

    /**
     * Returns the number of edges in the graph.
     * (Counts each undirected edge once.)
     */
    public int edgeCount() {
        int count = adjacency.values().stream().mapToInt(List::size).sum();
        return count / 2; // Each edge counted twice in undirected graph
    }

    /**
     * Checks if a node exists in the graph.
     */
    public boolean containsNode(String id) {
        return nodes.contains(id);
    }
}