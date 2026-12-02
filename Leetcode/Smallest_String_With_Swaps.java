package Leetcode;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Smallest_String_With_Swaps {

    public static String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        StringBuilder ans = new StringBuilder(s);
        List<List<Integer>> list = new ArrayList<>();
        ArrayList<Integer>[] graph = new ArrayList[n];
        for (int i = 0; i < n; i++) {
            graph[i] = new ArrayList<>();
        }
        for (int i = 0; i < pairs.size(); i++) {
            graph[pairs.get(i).get(0)].add(pairs.get(i).get(1));
            graph[pairs.get(i).get(1)].add(pairs.get(i).get(0));
        }
        boolean vis[] = new boolean[n];
        for (int i = 0; i < n; i++) {
            List<Integer> index = new ArrayList<>();
            if (!vis[i]) {
                dfs(graph, i, vis, index);
                list.add(new ArrayList<>(index));
            }
        }
        for (int i = 0; i < list.size(); i++) {
            List<Integer> temp = list.get(i);
            char[] str = new char[temp.size()];
            for (int j = 0; j < temp.size(); j++) {
                str[j] = s.charAt(temp.get(j));
            }
            Arrays.sort(str);
            Collections.sort(temp);
            for (int j = 0; j < temp.size(); j++) {
                ans.setCharAt(temp.get(j), str[j]);
            }
        }
        return ans.toString();
    }

    public static void dfs(ArrayList<Integer>[] graph, int src, boolean vis[], List<Integer> index) {
        vis[src] = true;
        index.add(src);
        for (int i = 0; i < graph[src].size(); i++) {
            if (!vis[graph[src].get(i)]) {
                dfs(graph, graph[src].get(i), vis, index);
            }
        }
    }

    public static void main(String[] args) {
        String s = "dcab";

        List<List<Integer>> pairs = new ArrayList<>();

        pairs.add(Arrays.asList(0, 3));
        pairs.add(Arrays.asList(1, 2));

        System.out.println(smallestStringWithSwaps(s, pairs));
    }
}
