public class TrieNode {

    public static final int SIZE = 26;

    TrieNode[] child;
    boolean finish;

    public TrieNode() {
        child = new TrieNode[SIZE];
        finish = false;
    }
}