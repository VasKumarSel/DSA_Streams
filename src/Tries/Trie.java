package Tries;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Trie {

    private TrieNode root;

    public Trie(){
        root = new TrieNode();
    }

    public void insert(String word){
        TrieNode currentNode = root;
        for(Character letter: word.toCharArray()){
            if(!currentNode.children.containsKey(letter)){
                currentNode.children.put(letter, new TrieNode());
            }
            currentNode = currentNode.children.get(letter);
        }
        Set<Character> set = new HashSet<>();

        currentNode.wordCount++;
    }

    public int countWordsWithPrefix(String prefix){
        TrieNode currentNode = root;
        for(Character letter: prefix.toCharArray()){
            if(!currentNode.children.containsKey(letter)){
                return 0;
            }
            currentNode = currentNode.children.get(letter);
        }

        return countWords(currentNode);
    }

    public int countWords(TrieNode currentNode){
        int count = currentNode.wordCount;
        for(TrieNode child: currentNode.children.values()){
            count = count + countWords(child);
        }
        return count;
    }

}

class TrieNode{
    public Map<Character, TrieNode> children = new HashMap<>();
    public int wordCount;
}
