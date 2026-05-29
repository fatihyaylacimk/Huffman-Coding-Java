import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class HuffmanCoding {

    private HuffmanNode root;
    private Map<Character, String> huffmanCodes = new HashMap<>();

    public Map<Character, Integer> calculateFrequencies(String text) {
        Map<Character, Integer> frequencies = new HashMap<>();

        for (char character : text.toCharArray()) {
            frequencies.put(character, frequencies.getOrDefault(character, 0) + 1);
        }

        return frequencies;
    }

    public void buildHuffmanTree(Map<Character, Integer> frequencies) {
        PriorityQueue<HuffmanNode> queue = new PriorityQueue<>(
                (a, b) -> a.frequency - b.frequency
        );

        for (Map.Entry<Character, Integer> entry : frequencies.entrySet()) {
            queue.add(new HuffmanNode(entry.getKey(), entry.getValue()));
        }

        if (queue.size() == 1) {
            HuffmanNode onlyNode = queue.poll();
            root = new HuffmanNode(onlyNode.frequency, onlyNode, null);
            generateCodes(root, "");
            return;
        }

        while (queue.size() > 1) {
            HuffmanNode left = queue.poll();
            HuffmanNode right = queue.poll();

            HuffmanNode parent = new HuffmanNode(
                    left.frequency + right.frequency,
                    left,
                    right
            );

            queue.add(parent);
        }

        root = queue.poll();

        generateCodes(root, "");
    }

    private void generateCodes(HuffmanNode node, String code) {
        if (node == null) {
            return;
        }

        if (node.isLeaf()) {
            if (code.isEmpty()) {
                huffmanCodes.put(node.character, "0");
            } else {
                huffmanCodes.put(node.character, code);
            }
            return;
        }

        generateCodes(node.left, code + "0");
        generateCodes(node.right, code + "1");
    }

    public String encode(String text) {
        StringBuilder encodedText = new StringBuilder();

        for (char character : text.toCharArray()) {
            encodedText.append(huffmanCodes.get(character));
        }

        return encodedText.toString();
    }

    public String decode(String encodedText) {
        StringBuilder decodedText = new StringBuilder();

        HuffmanNode current = root;

        for (char bit : encodedText.toCharArray()) {
            if (bit == '0') {
                current = current.left;
            } else {
                current = current.right;
            }

            if (current != null && current.isLeaf()) {
                decodedText.append(current.character);
                current = root;
            }
        }

        return decodedText.toString();
    }

    public double calculateEntropy(Map<Character, Integer> frequencies, int totalCharacters) {
        double entropy = 0.0;

        for (int frequency : frequencies.values()) {
            double probability = (double) frequency / totalCharacters;
            entropy += probability * (Math.log(probability) / Math.log(2));
        }

        return -entropy;
    }

    public double calculateAverageCodeLength(Map<Character, Integer> frequencies, int totalCharacters) {
        double averageLength = 0.0;

        for (Map.Entry<Character, Integer> entry : frequencies.entrySet()) {
            char character = entry.getKey();
            int frequency = entry.getValue();

            double probability = (double) frequency / totalCharacters;
            int codeLength = huffmanCodes.get(character).length();

            averageLength += probability * codeLength;
        }

        return averageLength;
    }

    public int calculateFixedLengthSize(String text, int numberOfSymbols) {
        int bitsPerSymbol = (int) Math.ceil(Math.log(numberOfSymbols) / Math.log(2));
        return text.length() * bitsPerSymbol;
    }

    public Map<Character, String> getHuffmanCodes() {
        return huffmanCodes;
    }

    public HuffmanNode getRoot() {
        return root;
    }
}