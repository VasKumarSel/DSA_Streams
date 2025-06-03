package Tries;

import java.util.HashMap;
import java.util.Map;

public class ShortedtUniquePrefix {

}
//    public static void main(String[] args) {
//        String[] arr = new String[]{"zebra", "dog", "duck", "dove"};
//        int n = 4;
//        String[] result = new String[n];
//        Trie trie = new Trie();
//        for(String ar: arr){
//            trie.insert(ar);
//        }
//
//
////        TrieNode root = trie.root;
//
//
//        class Trie {
//            public TrieNode root;
//
//            public Trie(){
//                root = new TrieNode();
//            }
//
//            public void insert(String arr){
//                TrieNode currentNode = root;
//                for(Character ch: arr.toCharArray()){
//                    if(!currentNode.children.containsKey(ch)){
//                        currentNode.children.put(ch, new TrieNode(0));
//                    }
//                    currentNode = currentNode.children.get(ch);
//                    currentNode.frequency += 1;
//                }
//            }
//
//            public String findShortPrefixes(String s) {
//                TrieNode currentNode = root;
//                StringBuilder builder = new StringBuilder();
//                for(Character ch: s.toCharArray()){
//                    if(currentNode.frequency == 1)
//                        break;
//                    if(currentNode.children.containsKey(ch)){
//                        currentNode = currentNode.children.get(ch);
//                        builder.append(ch);
//                    }
//                }
//                return builder.toString();
//            }
//
//        }
//
//        class TrieNode {
//            public Map<Character, TrieNode> children = new HashMap<>();
//            public int frequency;
//
//            public TrieNode(){
//
//            }
//            public TrieNode(int frequency){
//                this.frequency = frequency;
//            }
//
//
//        }