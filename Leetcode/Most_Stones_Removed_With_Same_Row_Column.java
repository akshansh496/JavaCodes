package Leetcode;

import java.util.ArrayList;

public class Most_Stones_Removed_With_Same_Row_Column {

    public static int removeStones(int[][] stones) {
        int n = stones.length;
        ArrayList<Integer>[] graph = new ArrayList[n];
        for (int i = 0; i < n; i++) {
            graph[i] = new ArrayList<>();
        }
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (stones[i][0] == stones[j][0]
                        || stones[i][1] == stones[j][1]) {
                    graph[i].add(j);
                    graph[j].add(i);
                }
            }
        }
        boolean vis[] = new boolean[n];
        int count = 0;
        for (int i = 0; i < n; i++) {
            if (!vis[i]) {
                count++;
                helper(graph, vis, i);
            }
        }
        return n - count;
    }

    public static void helper(ArrayList<Integer>[] graph, boolean vis[], int src) {
        vis[src] = true;
        for (int i = 0; i < graph[src].size(); i++) {
            if (!vis[graph[src].get(i)]) {
                helper(graph, vis, graph[src].get(i));
            }
        }
    }

    public static void main(String[] args) {
        int stones[][] = {{0, 0}, {0, 2}, {1, 1}, {2, 0}, {2, 2}};
        System.out.println(removeStones(stones));
    }
}
