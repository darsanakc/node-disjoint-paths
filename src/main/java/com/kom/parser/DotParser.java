package com.kom.parser;

import com.kom.graph.Graph;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Minimal parser for Graphviz DOT files.
 *
 * As per task requirements: ignores all node and edge attributes.
 * Only extracts node IDs and undirected edges (using -- syntax).
 */
public class DotParser {

    // Pattern to match edges: "n0 -- n35" (ignores attributes in [...])
    private static final Pattern EDGE_PATTERN = Pattern.compile("(n\\d+)\\s*--\\s*(n\\d+)");

    // Pattern to match node declarations: "n0 [" (optional, edges imply nodes)
    private static final Pattern NODE_PATTERN = Pattern.compile("(n\\d+)\\s*\\[");

    /**
     * Parses a Graphviz DOT file and returns a Graph object.
     *
     * @param filepath Path to the .dot file
     * @return Parsed Graph object with nodes and edges
     * @throws IOException if file cannot be read
     */
    public static Graph parse(String filepath) throws IOException {
        Graph graph = new Graph();
        String content = new String(Files.readAllBytes(Paths.get(filepath)));

        // Extract explicit node declarations (optional but ensures isolated nodes are included)
        Matcher nodeMatcher = NODE_PATTERN.matcher(content);
        while (nodeMatcher.find()) {
            graph.addNode(nodeMatcher.group(1));
        }

        // Extract edges and implicitly add nodes
        Matcher edgeMatcher = EDGE_PATTERN.matcher(content);
        while (edgeMatcher.find()) {
            String source = edgeMatcher.group(1);
            String target = edgeMatcher.group(2);
            graph.addEdge(source, target);
        }

        return graph;
    }
}