package com.kom.graph;

import java.util.*;

/**
 * Represents a flow network for max-flow algorithms.
 * Uses adjacency matrix for residual capacities (efficient for small/medium graphs).
 */
public class FlowNetwork {
    // Maps node ID to integer index for efficient array access
    private final Map<String, Integer> nodeToIndex = new HashMap<>();
    private final List<String> indexToNode = new ArrayList<>();

    // Residual capacity matrix: capacity[u][v] = remaining capacity from u to v
    private final int[][] capacity;

    private int nodeCount = 0;

    /**
     * Creates a flow network with pre-allocated space for maxNodes.
     */
    public FlowNetwork(int maxNodes) {
        capacity = new int[maxNodes][maxNodes];
    }

    /**
     * Adds a node to the network and returns its integer index.
     * If node already exists, returns its existing index.
     */
    public int addNode(String id) {
        if (!nodeToIndex.containsKey(id)) {
            nodeToIndex.put(id, nodeCount);
            indexToNode.add(id);
            nodeCount++;
        }
        return nodeToIndex.get(id);
    }

    /**
     * Gets the integer index of a node, or -1 if not found.
     */
    public int getIndex(String id) {
        return nodeToIndex.getOrDefault(id, -1);
    }

    /**
     * Adds a directed edge with given capacity.
     * If edge already exists, overwrites the capacity.
     */
    public void addEdge(String from, String to, int cap) {
        int u = addNode(from);
        int v = addNode(to);
        capacity[u][v] = cap;
        // Note: residual graph starts with 0 reverse capacity
    }

    /**
     * Gets the current residual capacity from u to v.
     */
    public int getCapacity(int u, int v) {
        if (u < 0 || v < 0 || u >= nodeCount || v >= nodeCount) {
            return 0;
        }
        return capacity[u][v];
    }

    /**
     * Updates residual capacities: subtract delta from u->v, add to v->u.
     * Used when pushing flow along an augmenting path.
     */
    public void updateCapacity(int u, int v, int delta) {
        if (u >= 0 && v >= 0 && u < nodeCount && v < nodeCount) {
            capacity[u][v] -= delta;
            capacity[v][u] += delta;
        }
    }

    /**
     * Returns the number of nodes in the network.
     */
    public int size() {
        return nodeCount;
    }

    /**
     * Returns the original node ID for a given index.
     */
    public String getNodeName(int index) {
        if (index < 0 || index >= indexToNode.size()) {
            return null;
        }
        return indexToNode.get(index);
    }
}