/**
 * LeetCode 3067: Count Pairs of Connectable Servers in a Weighted Tree Network
 * Source: https://leetcode.com/problems/count-pairs-of-connectable-servers-in-a-weighted-tree-network/
 *
 * Problem summary:
 * Servers labeled 0 through n - 1 form an undirected weighted tree. Each
 * edges entry [u, v, weight] describes a connection and its distance.
 * For every center server c, count unordered pairs of other servers a and b
 * (using a < b to count each pair once) that satisfy both requirements:
 * - Each distance from c to an endpoint is a multiple of signalSpeed.
 * - The two paths from c have no edge in common.
 * Return an array of n counts, indexed by the center server.
 *
 * Examples:
 * - edges = [[0,1,1],[1,2,5],[2,3,13],[3,4,9],[4,5,2]], signalSpeed = 1
 *   Result: [0,4,6,6,4,0].
 * - edges = [[0,6,3],[6,5,3],[0,3,1],[3,2,7],[3,1,6],[3,4,2]],
 *   signalSpeed = 3. Result: [2,0,0,0,0,0,2].
 *
 * Limits: 2 to 1000 servers; exactly n - 1 edges, each containing three
 * integers. Endpoint labels range from 0 to n - 1. Edge weights and
 * signalSpeed each range from 1 to 1,000,000. The input always forms a tree.
 */

import java.util.ArrayList;

class Solution {
    int mod;
    ArrayList<ArrayList<int[]>> graph = new ArrayList<>();

    public int[] countPairsOfConnectableServers(int[][] edges, int signalSpeed) {
        int n = edges.length + 1;
        mod = signalSpeed;
        int[] answers = new int[n];

        for (int i = 0; i < n; ++i) {
            graph.add(new ArrayList<>());
        }

        for (int[] edge : edges) {
            int a = edge[0];
            int b = edge[1];
            int weight = edge[2];

            graph.get(a).add(new int[] { b, weight });
            graph.get(b).add(new int[] { a, weight });
        }

        for (int center = 0; center < graph.size(); center++) {
            int sub_count = 0;
            for (int[] node : graph.get(center)) {
                int branchCount = DFScount(node[0], center, node[1]);
                answers[center] += sub_count * branchCount;
                sub_count += branchCount;

            }
        }
        return answers;
    }

    private int DFScount(int node, int parent, int dist) {
        int count = 0;
        if (dist % mod == 0) {
            count++;
        }
        for (int[] neighbor : graph.get(node)) {
            if (neighbor[0] == parent)
                continue;
            count += DFScount(neighbor[0], node, dist + neighbor[1]);
        }
        return count;
    }
}
