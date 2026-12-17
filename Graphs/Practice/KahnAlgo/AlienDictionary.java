package Graphs.Practice.KahnAlgo;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Queue;

public class AlienDictionary {

        public String findOrder(String[] words) {

            ArrayList<ArrayList<Integer>> graph = new ArrayList<>();
            for (int i = 0; i < 26; i++) {
                graph.add(new ArrayList<>());
            }

            boolean[] present = new boolean[26];
            int totalUnique = 0;
            for (String word : words) {
                for (int i = 0; i < word.length(); i++) {
                    int idx = word.charAt(i) - 'a';
                    if (!present[idx]) {
                        present[idx] = true;
                        totalUnique++;
                    }
                }
            }

            int[] indegree = new int[26];


            for (int i = 1; i < words.length; i++) {
                String w1 = words[i - 1];
                String w2 = words[i];
                int minLen = Math.min(w1.length(), w2.length());
                boolean foundDiff = false;

                for (int j = 0; j < minLen; j++) {
                    if (w1.charAt(j) != w2.charAt(j)) {
                        int u = w1.charAt(j) - 'a';
                        int v = w2.charAt(j) - 'a';
                        graph.get(u).add(v);
                        indegree[v]++;
                        foundDiff = true;
                        break;
                    }
                }

                // Invalid prefix case: "abc" before "ab"
                if (!foundDiff && w1.length() > w2.length()) {
                    return "";
                }
            }


            Queue<Integer> queue = new ArrayDeque<>();
            for (int i = 0; i < 26; i++) {
                if (present[i] && indegree[i] == 0) {
                    queue.offer(i);
                }
            }

            StringBuilder order = new StringBuilder();
            while (!queue.isEmpty()) {
                int polled = queue.poll();
                order.append((char) (polled + 'a'));

                for (int nbr : graph.get(polled)) {
                    indegree[nbr]--;
                    if (indegree[nbr] == 0) {
                        queue.offer(nbr);
                    }
                }
            }

            return order.length() == totalUnique ? order.toString() : "";
        }

}
