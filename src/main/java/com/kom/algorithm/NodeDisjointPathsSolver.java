package com.kom.algorithm;

import com.kom.graph.Graph;
import com.kom.graph.FlowNetwork;
import java.util.*;

/**
 * Calculates the number of node-disjoint paths between two nodes
 * using max-flow with node-splitting transformation.
 *
 * Algorithm: Transform graph so each intermediate node has capacity 1,
 * then run Edmonds-Karp max-flow. The max flow value equals the number
 * of node-disjoint paths.
 */
public class NodeDisjointPathsSolver {

    // All capacities are 1 for counting node-disjoint paths
    private static final int CAPACITY = 1;

    /**
     * Transforms an undirected graph into a flow network for node-disjoint paths.
     *
     * Node splitting: each intermediate node v becomes v_in -> v_out (capacity 1)
     * Source and target have higher capacity to allow multiple paths through them.
     */
    public static FlowNetwork transformForNodeDisjointPaths(Graph graph, String source, String target) {
        // Allocate space: each node splits into 2, plus buffer
        FlowNetwork flow = new FlowNetwork(graph.size() * 2 + 2);

        Map<String, String> nodeIn = new HashMap<>();
        Map<String, String> nodeOut = new HashMap<>();

        // Step 1: Create v_in and v_out for each node
        for (String node : graph.getNodes()) {
            nodeIn.put(node, node + "_in");
            nodeOut.put(node, node + "_out");

            // Capacity: graph.size() for source/target (can be used by all paths)
            // Capacity: 1 for intermediate nodes (used at most once)
            int capacity = (node.equals(source) || node.equals(target))
                    ? graph.size()
                    : CAPACITY;
            flow.addEdge(nodeIn.get(node), nodeOut.get(node), capacity);
        }

        // Step 2: Convert undirected edges to directed edges in flow network
        // Original edge (u,v) becomes: u_out -> v_in and v_out -> u_in
        // All edge capacities = 1 for path counting
        for (String node : graph.getNodes()) {
            for (String neighbor : graph.getNeighbors(node)) {
                // Process each undirected edge only once (avoid duplicates)
                if (node.compareTo(neighbor) < 0) {
                    flow.addEdge(nodeOut.get(node), nodeIn.get(neighbor), CAPACITY);
                    flow.addEdge(nodeOut.get(neighbor), nodeIn.get(node), CAPACITY);
                }
            }
        }

        return flow;
    }

    /**
     * Calculates the number of node-disjoint paths between source and target.
     *
     * @param graph The input undirected graph
     * @param source The source node ID
     * @param target The target node ID
     * @return Number of node-disjoint paths (0 if no path exists)
     */
    public static int countNodeDisjointPaths(Graph graph, String source, String target) {
        // Edge cases
        if (source.equals(target)) {
            return 0; // By definition: no "path" from node to itself
        }
        if (!graph.getNodes().contains(source) || !graph.getNodes().contains(target)) {
            return 0; // Invalid node IDs
        }

        // Transform graph to flow network
        FlowNetwork flow = transformForNodeDisjointPaths(graph, source, target);

        // Source is source_out, sink is target_in in the transformed network
        String sourceNode = source + "_out";
        String sinkNode = target + "_in";

        return edmondsKarp(flow, sourceNode, sinkNode);
    }

    /**
     * Edmonds-Karp algorithm: BFS-based Ford-Fulkerson for computing max flow.
     *
     * @param flow The flow network with residual capacities
     * @param sourceName Name of the source node in the flow network
     * @param sinkName Name of the sink node in the flow network
     * @return Maximum flow value (equals number of node-disjoint paths)
     */
    private static int edmondsKarp(FlowNetwork flow, String sourceName, String sinkName) {
        int source = flow.getIndex(sourceName);
        int sink = flow.getIndex(sinkName);

        if (source == -1 || sink == -1) {
            return 0; // Invalid node names
        }

        int maxFlow = 0;
        int n = flow.size();

        while (true) {
            // BFS to find shortest augmenting path
            int[] parent = new int[n];
            Arrays.fill(parent, -1);
            parent[source] = -2; // Mark source as visited

            int[] pathFlow = new int[n];
            pathFlow[source] = Integer.MAX_VALUE;

            Queue<Integer> queue = new LinkedList<>();
            queue.offer(source);

            boolean foundPath = false;

            while (!queue.isEmpty() && !foundPath) {
                int u = queue.poll();

                for (int v = 0; v < n; v++) {
                    // If v is unvisited and there's residual capacity
                    if (parent[v] == -1 && flow.getCapacity(u, v) > 0) {
                        parent[v] = u;
                        pathFlow[v] = Math.min(pathFlow[u], flow.getCapacity(u, v));

                        if (v == sink) {
                            // Found augmenting path to sink
                            maxFlow += pathFlow[sink];

                            // Update residual capacities along the path
                            int cur = sink;
                            while (cur != source) {
                                int prev = parent[cur];
                                flow.updateCapacity(prev, cur, pathFlow[sink]);
                                cur = prev;
                            }
                            foundPath = true;
                            break;
                        }
                        queue.offer(v);
                    }
                }
            }

            // No augmenting path found -> max flow reached
            if (!foundPath) {
                break;
            }
        }

        return maxFlow;
    }
}