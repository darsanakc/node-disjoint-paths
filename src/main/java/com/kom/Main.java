package com.kom;

import com.kom.graph.Graph;
import com.kom.parser.DotParser;
import com.kom.algorithm.NodeDisjointPathsSolver;

/**
 * Main entry point for the node-disjoint paths calculator.
 *
 * Usage: java com.kom.Main <path-to-dot-file> [source] [target]
 * If no source/target provided, runs predefined test pairs.
 */
public class Main {
    public static void main(String[] args) {
        try {
            // Default path to DOT file in resources
            String dotFilePath = "src/main/resources/Graph.dot";

            System.out.println("=== Node-Disjoint Paths Calculator ===");
            System.out.println("Parsing DOT file: " + dotFilePath);

            Graph graph = DotParser.parse(dotFilePath);

            System.out.println("✓ Successfully parsed!");
            System.out.println("  Nodes: " + graph.size());
            System.out.println("  Edges: " + graph.edgeCount());
            System.out.println();

            // Test pairs: {source, target}
            // Using "->" instead of unicode arrow to avoid terminal encoding issues
            String[][] testPairs = {
                    {"n0", "n40"},
                    {"n1", "n37"},
                    {"n0", "n1"},
                    {"n7", "n30"},
                    {"n4", "n36"}  // Additional test case
            };

            System.out.println("Calculating node-disjoint paths:");
            System.out.println("---------------------------------");
            for (String[] pair : testPairs) {
                String src = pair[0], tgt = pair[1];

                // Validate nodes exist
                if (!graph.containsNode(src) || !graph.containsNode(tgt)) {
                    System.out.printf("  %s -> %s : ERROR (node not found)%n", src, tgt);
                    continue;
                }

                int paths = NodeDisjointPathsSolver.countNodeDisjointPaths(graph, src, tgt);
                System.out.printf("  %s -> %s : %d node-disjoint path(s)%n", src, tgt, paths);
            }

            System.out.println();
            System.out.println("✓ Done! Ready for code review with Jonas.");

        } catch (Exception e) {
            System.err.println("✗ Error: " + e.getMessage());
            e.printStackTrace();
            System.exit(1);
        }
    }
}