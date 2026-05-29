import java.util.Map;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("===================================");
        System.out.println("       HUFFMAN CODING PROJECT       ");
        System.out.println("===================================");

        System.out.print("Enter a text to encode: ");
        String text = scanner.nextLine();

        if (text.isEmpty()) {
            System.out.println("Text cannot be empty.");
            return;
        }

        HuffmanCoding huffmanCoding = new HuffmanCoding();

        Map<Character, Integer> frequencies = huffmanCoding.calculateFrequencies(text);

        huffmanCoding.buildHuffmanTree(frequencies);

        String encodedText = huffmanCoding.encode(text);

        String decodedText = huffmanCoding.decode(encodedText);

        int originalBits = text.length() * 8;
        int compressedBits = encodedText.length();
        int fixedLengthBits = huffmanCoding.calculateFixedLengthSize(text, frequencies.size());

        double compressionRatio = (double) compressedBits / originalBits * 100;
        double savingPercentage = 100 - compressionRatio;

        double entropy = huffmanCoding.calculateEntropy(frequencies, text.length());
        double averageCodeLength = huffmanCoding.calculateAverageCodeLength(frequencies, text.length());
        double efficiency = (entropy / averageCodeLength) * 100;

        System.out.println("\nCharacter Frequencies:");
        for (Map.Entry<Character, Integer> entry : frequencies.entrySet()) {
            System.out.println("'" + entry.getKey() + "' : " + entry.getValue());
        }

        System.out.println("\nHuffman Codes:");
        for (Map.Entry<Character, String> entry : huffmanCoding.getHuffmanCodes().entrySet()) {
            System.out.println("'" + entry.getKey() + "' : " + entry.getValue());
        }

        System.out.println("\nOriginal Text:");
        System.out.println(text);

        System.out.println("\nEncoded Text:");
        System.out.println(encodedText);

        System.out.println("\nDecoded Text:");
        System.out.println(decodedText);

        System.out.println("\nCompression Information:");
        System.out.println("Original size using ASCII: " + originalBits + " bits");
        System.out.println("Fixed-length coding size: " + fixedLengthBits + " bits");
        System.out.println("Huffman compressed size: " + compressedBits + " bits");

        System.out.printf("Compression ratio: %.2f%%\n", compressionRatio);
        System.out.printf("Saving percentage: %.2f%%\n", savingPercentage);

        System.out.println("\nInformation Theory Values:");
        System.out.printf("Entropy H(X): %.4f bits/symbol\n", entropy);
        System.out.printf("Average code length L: %.4f bits/symbol\n", averageCodeLength);
        System.out.printf("Coding efficiency: %.2f%%\n", efficiency);

        System.out.println("\nHuffman Coding gives shorter codes to frequent characters");
        System.out.println("and longer codes to less frequent characters.");

        HuffmanTreeVisualizer.showTree(
                huffmanCoding.getRoot(),
                huffmanCoding.getHuffmanCodes()
        );

        scanner.close();
    }
}
