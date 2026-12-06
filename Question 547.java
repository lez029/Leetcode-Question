/**
 * LeetCode 547: Number of Provinces
 * Source: https://leetcode.com/problems/number-of-provinces/
 *
 * Problem summary:
 * The square matrix isConnected describes direct connections among n cities:
 * entry [i][j] is 1 when cities i and j are directly linked, and 0 otherwise.
 * Cities can also reach one another through a chain of direct connections.
 * A province contains every city in one connected component, with no
 * connections to cities outside that component. Count these provinces.
 * An isolated city forms a province of its own.
 *
 * Examples:
 * - [[1,1,0],[1,1,0],[0,0,1]] -> 2: cities 0 and 1 share one province,
 *   while city 2 forms another.
 * - [[1,0,0],[0,1,0],[0,0,1]] -> 3: all three cities are isolated.
 *
 * Limits: There are 1 to 200 cities. The input has n rows and n columns,
 * contains only 0 or 1, is symmetric, and has 1 in every diagonal entry.
 */

import java.util.HashSet;
import java.util.Set;

class Solution {
    public int findCircleNum(int[][] isConnected) {
        Set<Integer> uniqueParent = new HashSet<>();
        int n = isConnected.length;
        int[] parent = new int[n];
        for (int i = 0; i < n; ++i) {
            parent[i] = i;
        }

        for (int i = 0; i < n; ++i) {
            for (int j = i + 1; j < n; ++j) {
                if (isConnected[i][j] == 1) {
                    int rootI = find(i, parent);
                    int rootJ = find(j, parent);
                    if (rootI != rootJ) {
                        parent[rootI] = rootJ;
                    }
                }
            }
        }

        for (int i = 0; i < n; ++i) {
            int root = find(i, parent);
            uniqueParent.add(root);
        }

        return uniqueParent.size();
    }

    private int find(int city, int[] parent) {
        if (parent[city] != city) {
            city = find(parent[city], parent);
        }
        return city;
    }
}

class RevisedSolutionWithChatGPT {
    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
        int count = n;
        int[] parent = new int[n];
        for (int i = 0; i < n; ++i) {
            parent[i] = i;
        }

        for (int i = 0; i < n; ++i) {
            for (int j = i + 1; j < n; ++j) {
                if (isConnected[i][j] == 1) {
                    int rootI = find(i, parent);
                    int rootJ = find(j, parent);
                    if (rootI != rootJ) {
                        parent[rootI] = rootJ;
                        count--;
                    }
                }
            }
        }

        return count;
    }

    private int find(int city, int[] parent) {
        if (parent[city] != city) {
            parent[city] = find(parent[city], parent);
        }
        return parent[city];
    }
}
