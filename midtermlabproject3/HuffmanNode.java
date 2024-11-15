//Contreras
    public class HuffmanNode implements Comparable<HuffmanNode> {
    private char character;       
    private int frequency;       
    private HuffmanNode left;    
    private HuffmanNode right;   

    public HuffmanNode(char character, int frequency) {
        this.character = character;
        this.frequency = frequency;
        this.left = null;
        this.right = null;
    }

    public HuffmanNode(int frequency, HuffmanNode left, HuffmanNode right) {
        this.character = '\0'; 
        this.frequency = frequency;
        this.left = left;
        this.right = right;
    }

    public char getCharacter() {
        return character;
    }

    public int getFrequency() {
        return frequency;
    }

    public HuffmanNode getLeft() {
        return left;
    }

    public HuffmanNode getRight() {
        return right;
    }

    public int compareTo(HuffmanNode other) {
        return this.frequency - other.frequency;
    }

    public boolean isLeaf() {
        return this.left == null && this.right == null;
    }
}