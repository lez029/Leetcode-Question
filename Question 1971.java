/**
 * LeetCode 1971: Find if Path Exists in Graph
 * Source: https://leetcode.com/problems/find-if-path-exists-in-graph/
 *
 * Problem summary:
 * An undirected graph has n vertices labeled 0 through n - 1. Each entry
 * [u, v] in edges connects those two vertices in both directions. There are
 * no repeated connections or connections from a vertex to itself.
 * Determine whether destination is reachable from source. Return true when
 * a path exists and false otherwise; a vertex is reachable from itself.
 *
 * Examples:
 * - n = 3, edges = [[0,1],[1,2],[2,0]], source = 0, destination = 2
 *   Result: true (the direct edge 0 -> 2 is one possible path).
 * - n = 6, edges = [[0,1],[0,2],[3,5],[5,4],[4,3]],
 *   source = 0, destination = 5. Result: false (separate components).
 *
 * Limits: 1 to 200,000 vertices and 0 to 200,000 edges. Each edge contains
 * two distinct vertex labels. All endpoint, source, and destination labels
 * range from 0 to n - 1.
 */

import java.util.ArrayList;
import java.util.Deque;
import java.util.ArrayDeque;

class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        ArrayList<ArrayList<Integer>> graph = new ArrayList<>();
        Deque<Integer> stack = new ArrayDeque<>();
        if (source == destination)
            return true;

        boolean[] visited = new boolean[n];
        for (int i = 0; i < n; ++i) {
            graph.add(new ArrayList<Integer>());
        }

        for (int[] edge : edges) {
            int a = edge[0];
            int b = edge[1];
            graph.get(a).add(b);
            graph.get(b).add(a);
        }

        stack.push(source);
        visited[source] = true;

        while (!stack.isEmpty()) {
            int node = stack.pop();
            for (int next : graph.get(node)) {
                if (next == destination)
                    return true;
                if (visited[next])
                    continue;
                stack.push(next);
                visited[next] = true;
            }
        }
        return false;

    }
}
