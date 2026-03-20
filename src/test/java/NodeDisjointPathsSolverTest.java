package com.kom.algorithm;

import com.kom.graph.Graph;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for NodeDisjointPathsSolver.
 */
class NodeDisjointPathsSolverTest {

    @Test
    void testSimpleChain() {
        // Graph: A -- B -- C (only 1 path from A to C)
        Graph g = new Graph();
        g.addEdge("A", "B");
        g.addEdge("B", "C");

        int result = NodeDisjointPathsSolver.countNodeDisjointPaths(g, "A", "C");
        assertEquals(1, result, "Chain graph should have 1 node-disjoint path");
    }

    @Test
    void testTwoParallelPaths() {
        // Graph: A--B--D and A--C--D (2 disjoint paths)
        Graph g = new Graph();
        g.addEdge("A", "B"); g.addEdge("B", "D");
        g.addEdge("A", "C"); g.addEdge("C", "D");

        int result = NodeDisjointPathsSolver.countNodeDisjointPaths(g, "A", "D");
        assertEquals(2, result, "Two parallel paths should yield 2 disjoint paths");
    }

    @Test
    void testNoPath() {
        // Disconnected components
        Graph g = new Graph();
        g.addEdge("A", "B");
        g.addEdge("C", "D");

        int result = NodeDisjointPathsSolver.countNodeDisjointPaths(g, "A", "D");
        assertEquals(0, result, "Disconnected nodes should have 0 paths");
    }

    @Test
    void testSourceEqualsTarget() {
        Graph g = new Graph();
        g.addEdge("A", "B");

        int result = NodeDisjointPathsSolver.countNodeDisjointPaths(g, "A", "A");
        assertEquals(0, result, "Source equals target should return 0");
    }

    @Test
    void testInvalidNodes() {
        Graph g = new Graph();
        g.addEdge("A", "B");

        int result = NodeDisjointPathsSolver.countNodeDisjointPaths(g, "A", "Z");
        assertEquals(0, result, "Non-existent target node should return 0");
    }

    @Test
    void testDirectConnection() {
        // Graph: A -- B (direct edge, 1 path)
        Graph g = new Graph();
        g.addEdge("A", "B");

        int result = NodeDisjointPathsSolver.countNodeDisjointPaths(g, "A", "B");
        assertEquals(1, result, "Direct connection should yield 1 path");
    }

    @Test
    void testStarGraph() {
        // Graph: center connected to A, B, C, D
        // Paths from A to B must go through center -> only 1 disjoint path
        Graph g = new Graph();
        g.addEdge("center", "A");
        g.addEdge("center", "B");
        g.addEdge("center", "C");
        g.addEdge("center", "D");

        int result = NodeDisjointPathsSolver.countNodeDisjointPaths(g, "A", "B");
        assertEquals(1, result, "Star graph: only 1 path through center");
    }
}