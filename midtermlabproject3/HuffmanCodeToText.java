import java.util.*;
public class HuffmanCodeToText {
    private String code;
    private HuffmanNode root; // References HuffmanNode


    /**
     * Prompts the user to input the Huffman code to be converted.
     */

    public void inputHuffmanCode() {
        Scanner kbd = new Scanner(System.in);
        System.out.println("Input Huffman Code: ");
        code = kbd.nextLine();
    }


    /**
     * Decodes the Huffman code by iterating through each bit in the encoded string.
     * It checks if the Huffman tree has been initialized, and if so, it traverses the tree
     * based on the bits ('0' or '1'). If a leaf node is reached, the corresponding character
     * is appended to the decoded text. After decoding a character, it returns to the root of the tree.
     *
     * @return The decoded text as a string.
     * @throws IllegalStateException if the Huffman Tree has not been initialized.
     */
    public String huffmanCodeConverter() {
        if (root == null) { // Checks if the huffman tree has been initialized
            throw new IllegalStateException("Huffman Tree not initialized.");
        }

        StringBuilder decodedText = new StringBuilder(); // Builds decoded text character by character
        HuffmanNode current = root; // Start traversal from the root node

        for (char bit : huffmanCode.toCharArray()) { // Iterates over each character in the Huffman Code
            current = (but == '0') ? current.left : current.right; // Traverse left or right based on the bit

            // If a leaf node is reached, append the character and reset traversal to the root
            if (current.isLeaf()) {
                decodedText.append(current.character);
                current = root; // Reset to root after decoding a character
            }
        }

        return decodedText.toString();
    }

    /**
     * Sets the root of the Huffman Tree.
     * 
     * @param root The root node of the Huffman tree.
     */

    public void setRoot(HuffmanNode root) {
        this.root = root;
    }

    /**
     * Displays the decoded text.
     */
    public void displayText(String text) {
        if (text == null || text.isEmpty()) {
            errorPrompt("Decoded text is empty.");
        } else {
            System.out.println("Decoded Text: " + text);
        }
    }

    /**
     * Displays an error message.
     */
    public void errorPrompt(String message) {
        System.out.println("Error: " + message);
    }

    public static void main(String[] args) {
        HuffmanCodeToText huffmanDecoder = new HuffmanCodeToText();
        
        // Sample setup and execution
        // huffmanDecoder.setRoot(yourHuffmanTreeRootNode); // Initialize root with Huffman Tree root node
        huffmanDecoder.inputHuffmanCode();

        try {
            String decodedText = huffmanDecoder.huffmanCodeConverter();
            huffmanDecoder.displayText(decodedText);
        } catch (IllegalStateException e) {
            huffmanDecoder.errorPrompt(e.getMessage());
        }
    }
}

