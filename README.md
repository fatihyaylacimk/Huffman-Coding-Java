# Huffman Coding Java Project

## Overview

This project is a Java implementation of the Huffman Coding algorithm.

Huffman Coding is a lossless data compression technique. It gives shorter binary codes to frequent characters and longer binary codes to less frequent characters.

The project was developed using IntelliJ IDEA.

## Features

* Calculates character frequencies
* Builds the Huffman Tree
* Generates Huffman binary codes
* Encodes input text
* Decodes encoded text back to original text
* Shows compression information
* Calculates entropy
* Calculates average code length
* Calculates coding efficiency
* Visualizes the Huffman Tree

## Technologies Used

* Java
* IntelliJ IDEA
* Java Swing for tree visualization

## Project Structure

```text
Huffman-Coding-Java
│
└── src
    ├── Main.java
    ├── HuffmanNode.java
    ├── HuffmanCoding.java
    └── HuffmanTreeVisualizer.java
```

## How It Works

1. The user enters a text.
2. The program counts the frequency of each character.
3. The Huffman Tree is built using the character frequencies.
4. Binary Huffman codes are generated from the tree.
5. The input text is encoded using these codes.
6. The encoded text is decoded back to the original text.
7. Compression results and Information Theory values are displayed.
8. The Huffman Tree is shown visually.

## Example Input

```text
information theory
```

## Example Output

```text
Character Frequencies:
' ' : 1
'a' : 1
'r' : 2
't' : 2
'e' : 1
'f' : 1
'h' : 1
'i' : 2
'y' : 1
'm' : 1
'n' : 2
'o' : 3

Original Text:
information theory

Decoded Text:
information theory

Compression Information:
Original size using ASCII: 144 bits
Fixed-length coding size: 72 bits
Huffman compressed size: 63 bits
Compression ratio: 43.75%
Saving percentage: 56.25%

Information Theory Values:
Entropy H(X): 3.4613 bits/symbol
Average code length L: 3.5000 bits/symbol
Coding efficiency: 98.89%
```

## Main Idea

Huffman Coding compresses text by giving shorter codes to frequent characters and longer codes to less frequent characters.

The left branch of the Huffman Tree represents `0`, and the right branch represents `1`.

The binary code of each character is found by following the path from the root node to that character.

## How to Run

1. Open the project in IntelliJ IDEA.
2. Open `Main.java`.
3. Run the program.
4. Enter a text in the console.
5. View the encoded text, decoded text, compression results, and Huffman Tree.

## Author

Fatih Yaylacı
