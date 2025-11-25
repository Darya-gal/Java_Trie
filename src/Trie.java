import java.util.ArrayList;
import java.util.List;

public class Trie {

    private final TrieNode root = new TrieNode();

    public void insert(String word) {
        checkWord(word);

        TrieNode current = root;

        for (int i = 0; i < word.length(); i++) {
            char ch = word.charAt(i);
            int index = ch - 'a';

            if (current.child[index] == null) {
                current.child[index] = new TrieNode();
            }
            current = current.child[index];
        }

        current.finish = true;
    }

    public boolean contains(String word) {
        checkWord(word);

        TrieNode node = findNode(word);
        return node != null && node.finish;
    }

    public boolean startsWith(String prefix) {
        if (prefix == null) {
            throw new IllegalArgumentException("префикс не должен быть null!");
        }

        if (prefix.isEmpty()) return true;

        TrieNode node = findNode(prefix);
        return node != null;
    }

    public List<String> getByPrefix(String prefix) {
        if (prefix == null) {
            throw new IllegalArgumentException("префикс не должен быть  null!");
        }

        List<String> result = new ArrayList<String>();

        TrieNode node = root;
        StringBuilder sb = new StringBuilder();

        if (!prefix.isEmpty()) {
            node = findNode(prefix);
            if (node == null) return result;

            sb.append(prefix);
        }

        dfs(node, sb, result);
        return result;
    }

    private TrieNode findNode(String s) {
        TrieNode current = root;

        for (int i = 0; i < s.length(); i++) {
            int index = s.charAt(i) - 'a';

            if (index < 0 || index >= TrieNode.SIZE) {
                return null;
            }

            if (current.child[index] == null) {
                return null;
            }

            current = current.child[index];
        }

        return current;
    }

    private void dfs(TrieNode node, StringBuilder sb, List<String> result) {
        if (node.finish) {
            result.add(sb.toString());
        }

        for (int i = 0; i < TrieNode.SIZE; i++) {
            TrieNode next = node.child[i];
            if (next != null) {
                char ch = (char) ('a' + i);
                sb.append(ch);
                dfs(next, sb, result);
                sb.deleteCharAt(sb.length() - 1);
            }
        }
    }

    private void checkWord(String word) {
        if (word == null) throw new IllegalArgumentException("слово не должно быть null!");
        if (word.isEmpty()) throw new IllegalArgumentException("слово не должно быть пустым!");

        for (char ch : word.toCharArray()) {
            if (ch < 'a' || ch > 'z') {
                throw new IllegalArgumentException("слово должно состоять из букв от  'a' до 'z'!");
            }
        }
    }
}