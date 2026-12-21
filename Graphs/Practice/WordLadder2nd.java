package Graphs.Practice;

import java.util.*;

/*
Input: beginWord = "hit", endWord = "cog", wordList = ["hot","dot","dog","lot","log","cog"]
Output: [["hit","hot","dot","dog","cog"],["hit","hot","lot","log","cog"]]
Explanation: There are 2 shortest transformation sequences:
"hit" -> "hot" -> "dot" -> "dog" -> "cog"
"hit" -> "hot" -> "lot" -> "log" -> "cog"
 */
public class WordLadder2nd {
    public List<List<String>> findLadders(String beginWord, String endWord, List<String> wordList) {
        ArrayDeque<ArrayList<String>> queue = new ArrayDeque<>();
        HashSet<String> set = new HashSet<>();
        List<List<String>> ladders = new ArrayList<>();

        for (String w : wordList){
            if(!w.equals(beginWord)){
            set.add(w);
            }
        }

        ArrayList<String> initial = new ArrayList<>();
        initial.add(beginWord);
        queue.offer(initial);


        while(!queue.isEmpty()){
            int levelSize = queue.size();
            HashSet<String> toRemove = new HashSet<>();

            for (int k = 0; k < levelSize; k++) {

                ArrayList<String> paths = queue.poll();

                String s = paths.get(paths.size() - 1);
                if (s.equals(endWord)) {
                    ladders.add(paths);
                    continue;
                }

                int size = s.length();
                for (char c = 'a'; c <= 'z'; c++) {
                    for (int i = 0; i < size; i++) {
                        String word = s.substring(0, i) + c + s.substring(i + 1, size);
                        if (set.contains(word)) {
                            ArrayList<String> toOffer = new ArrayList<>(paths);
                            toOffer.add(word);
                            queue.offer(toOffer);

                            toRemove.add(word);
                        }
                    }
                }

            }

            for (String dist : toRemove) {
                set.remove(dist);
            }
        }

        return ladders;
    }
}
