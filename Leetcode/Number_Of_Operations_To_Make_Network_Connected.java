package Leetcode;

import java.util.ArrayList;

public class Number_Of_Operations_To_Make_Network_Connected {

    public static int makeConnected(int n, int[][] connections) {
        if (connections.length < n - 1) {
            return -1;
        }
        ArrayList<Integer>[] graph = new ArrayList[n];
        for (int i = 0; i < n; i++) {
            graph[i] = new ArrayList<>();
        }
        for (int i = 0; i < connections.length; i++) {
            graph[connections[i][0]].add(connections[i][1]);
            graph[connections[i][1]].add(connections[i][0]);
        }
        boolean vis[] = new boolean[n];
        int count = 0;
        for (int i = 0; i < n; i++) {
            if (!vis[i]) {
                count++;
                helper(graph, i, vis);
            }
        }
        return count - 1;
    }

    public static void helper(ArrayList<Integer>[] graph, int src, boolean vis[]) {
        vis[src] = true;
        for (int i = 0; i < graph[src].size(); i++) {
            if (!vis[graph[src].get(i)]) {
                helper(graph, graph[src].get(i), vis);
            }
        }
    }

    public static void main(String[] args) {
        int n = 6;
        int connections[][] = {{0, 1}, {0, 2}, {0, 3}, {1, 2}, {1, 3}};
        System.out.println(makeConnected(n, connections));
    }
}
