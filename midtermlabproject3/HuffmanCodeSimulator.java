import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class HuffmanCodeSimulator extends JFrame {
    private JTextField inputField;
    private JTextArea decodedTextArea;
    private JTable table;
    private JProgressBar progressBar;
    private JLabel binaryLabel, huffmanLabel, storageLabel, decodedTextLabel;
    private HuffmanNode root;
    private String code;

    public HuffmanCodeSimulator() {
        try {
            UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
        } catch (Exception e) {
            e.printStackTrace();
        }

        setTitle("Huffman Code Simulator");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(550, 450);

        // Initialize CardLayout and CardPanel
        CardLayout cLayout = new CardLayout();
        JPanel cPanel = new JPanel(cLayout);

        // Menu Buttons
        JButton toMenuButton = createStyledButton(
                "Back to Menu",
                "BackToMenu", // Action Command (if needed for identification)
                e -> cLayout.show(cPanel, "Menu")  // Action Listener
        );

        JButton toStorageSavingsButton = createStyledButton(
                "Go to Storage Savings",
                "StorageSavings", // Action Command (if needed for identification)
                e -> cLayout.show(cPanel, "Storage Savings")  // Action Listener
        );

        JButton toHuffmanToTextButton = createStyledButton(
                "Go to Huffman To Text",
                "HuffmanToText",
                e -> {
                    cLayout.show(cPanel, "Huffman to Text");
                }
        );

        /*
            create new buttons for each option, use createStyledButton for easier formatting
         */

        // Create Menu Panel with navigation buttons
        JPanel menuPanel = createMenuPanel();
        menuPanel.add(toStorageSavingsButton);
        menuPanel.add(toHuffmanToTextButton);
        /*
            add the buttons for each new option here
         */

        // Centered toMenuButton Panel
        JPanel backToMenuPanel = createMenuPanel();
        backToMenuPanel.setLayout(new FlowLayout(FlowLayout.CENTER));
        backToMenuPanel.add(toMenuButton);

        // Create Storage Savings Panel with a back button
        JPanel storageSavingsPanel = createStorageSavingsPanel();
        storageSavingsPanel.add(backToMenuPanel);

        // Create Huffman to Text Panel with back button
        JPanel huffmanToTextPanel = createHuffmanCodeToText();
        huffmanToTextPanel.add(backToMenuPanel);

        /*
            add other card layouts for each menu options here, include [backToMenuPanel] after every option
            to give user option to return to the menu
         */

        // Add panels to the CardLayout panel
        cPanel.add(menuPanel, "Menu");
        cPanel.add(storageSavingsPanel, "Storage Savings");
        cPanel.add(huffmanToTextPanel, "Huffman to Text");

        /*
            add the new card panels to the main cPanel
         */

        add(cPanel);
        setLocationRelativeTo(null); // Center the window
        setVisible(true);
    }

    // Creates default button style
    private JButton createStyledButton(String text, String actionCommand, ActionListener actionListener) {
        JButton button = new JButton(text);
        button.setBackground(new Color(100, 149, 237));
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setFocusPainted(false);
        button.addActionListener(actionListener);
        return button;
    }

    private JPanel createMenuPanel() {
        JPanel menuPanel = new JPanel();
        menuPanel.setLayout(new BoxLayout(menuPanel, BoxLayout.Y_AXIS));  // Vertical layout for buttons
        menuPanel.setBackground(new Color(245, 245, 245));  // Set a light background color
        menuPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        return menuPanel;
    }

    // Mabalot
    private JPanel createStorageSavingsPanel() {
        JPanel storageSavingsPanel = new JPanel();
        storageSavingsPanel.setBackground(new Color(245, 245, 245));
        storageSavingsPanel.setLayout(new BoxLayout(storageSavingsPanel, BoxLayout.Y_AXIS));
        storageSavingsPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Input Field Panel
        JPanel inputPanel = new JPanel();
        inputPanel.setBackground(new Color(245, 245, 245));
        inputPanel.setLayout(new FlowLayout(FlowLayout.LEFT));

        inputField = new JTextField(20);
        inputField.setFont(new Font("Arial", Font.PLAIN, 14));
        inputField.addActionListener(e -> convertToHuffman());

        JButton convertButton = createStyledButton(
                "Convert to Huffman",
                "ConvertToHuffman",
                e -> convertToHuffman()
        );

        inputPanel.add(new JLabel("Enter Text:"));
        inputPanel.add(inputField);
        inputPanel.add(convertButton);
        storageSavingsPanel.add(inputPanel);

        // Table for Character Frequencies
        table = new JTable(new DefaultTableModel(new Object[]{"Character", "Frequency", "Huffman Code"}, 0));
        table.setFont(new Font("Arial", Font.PLAIN, 14));
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));
        table.getTableHeader().setBackground(new Color(100, 149, 237));
        table.getTableHeader().setForeground(new Color(100, 149, 237));
        table.setRowHeight(24);

        JScrollPane tableScrollPane = new JScrollPane(table);
        tableScrollPane.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createEtchedBorder(), "Character Frequencies",
                TitledBorder.CENTER, TitledBorder.TOP, new Font("Arial", Font.BOLD, 14),
                new Color(70, 130, 180)));
        tableScrollPane.setPreferredSize(new Dimension(400, 200));
        storageSavingsPanel.add(tableScrollPane);

        // Labels and Progress Bar
        binaryLabel = new JLabel("Binary Length: 0 bits");
        binaryLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        huffmanLabel = new JLabel("Huffman Length: 0 bits");
        huffmanLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        storageLabel = new JLabel("Storage Saved:");
        storageLabel.setFont(new Font("Arial", Font.BOLD, 14));

        JPanel labelPanel = new JPanel();
        labelPanel.setLayout(new GridLayout(3, 1));
        labelPanel.setBackground(new Color(245, 245, 245));
        labelPanel.add(binaryLabel);
        labelPanel.add(huffmanLabel);
        labelPanel.add(storageLabel);

        progressBar = new JProgressBar(0, 100);
        progressBar.setStringPainted(true);
        progressBar.setFont(new Font("Arial", Font.BOLD, 14));
        progressBar.setForeground(new Color(245, 245, 245));
        progressBar.setBackground(new Color(200, 20, 20));
        progressBar.setPreferredSize(new Dimension(300, 50));
        progressBar.setBorder(new EmptyBorder(10, 10, 10, 10));

        storageSavingsPanel.add(labelPanel);
        storageSavingsPanel.add(progressBar);

        return storageSavingsPanel;
    }

     // Angcaway
    private JPanel createHuffmanCodeToText() {
        JPanel huffmanToTextPanel = new JPanel();
        huffmanToTextPanel.setBackground(new Color(245, 245, 245));
        huffmanToTextPanel.setLayout(new BoxLayout(huffmanToTextPanel, BoxLayout.Y_AXIS));
        huffmanToTextPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Input Field Panel
        JPanel inputPanel = new JPanel();
        inputPanel.setBackground(new Color(245, 245, 245));
        inputPanel.setLayout(new FlowLayout(FlowLayout.LEFT));

        inputField = new JTextField(20);
        inputField.setFont(new Font("Arial", Font.PLAIN, 14));
        inputField.addActionListener(e -> huffmanCodeConverter());

        JButton convertButton = createStyledButton(
                "Convert to Text",
                "huffmanCodeConverter",
                e -> huffmanCodeConverter()
        );

        inputPanel.add(new JLabel("Enter Huffman Code:"));
        inputPanel.add(inputField);
        inputPanel.add(convertButton);
        huffmanToTextPanel.add(inputPanel);

        // Label to display decoded text
        decodedTextLabel = new JLabel("Decoded Text: ");
        decodedTextLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        huffmanToTextPanel.add(decodedTextLabel);

        decodedTextArea = new JTextArea(5, 30);
        decodedTextArea.setFont(new Font("Arial", Font.PLAIN, 14));
        decodedTextArea.setLineWrap(true);
        decodedTextArea.setWrapStyleWord(true);
        decodedTextArea.setEditable(false);

        JScrollPane decodedTextScrollPane = new JScrollPane(decodedTextArea);
        decodedTextScrollPane.setPreferredSize(new Dimension(400, 100));
        huffmanToTextPanel.add(decodedTextScrollPane);

        binaryLabel = new JLabel("Binary Length: 0 bits");
        binaryLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        huffmanToTextPanel.add(binaryLabel);

        huffmanLabel = new JLabel("Huffman Length: 0 bits");
        huffmanLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        huffmanToTextPanel.add(huffmanLabel);

        return huffmanToTextPanel;
    }

    //Kerchaten   
    private void convertToHuffman() {
        String input = inputField.getText();
        Map<Character, Integer> frequencyMap = new HashMap<>();

        // Count frequency of each character
        for (char c : input.toCharArray()) {
            frequencyMap.put(c, frequencyMap.getOrDefault(c, 0) + 1);
        }

        // Build the Huffman Tree using HuffmanNode
        HuffmanNode root = buildHuffmanTree(frequencyMap);

        // Generate Huffman codes
        Map<Character, String> huffmanCodes = new HashMap<>();
        generateCodes(root, "", huffmanCodes); // this one

        // Calculate bit lengths and compression percentage
        int binaryLength = input.length() * 7; // 7 bits per character in ASCII
        double compressionPercentage = calculateCompressionPercentage(binaryLength, huffmanCodes, frequencyMap);

        // Update the frequency table
        updateFrequencyTable(frequencyMap, root);

        // Calculate Huffman length using the HuffmanNode methods
        int huffmanLength = 0;
        for (Map.Entry<Character, Integer> entry : frequencyMap.entrySet()) {
            huffmanLength += huffmanCodes.get(entry.getKey()).length() * entry.getValue();
        }

        // Update labels and progress bar
        binaryLabel.setText("Binary Length: " + binaryLength + " bits");
        huffmanLabel.setText("Huffman Length: " + huffmanLength + " bits");
        progressBar.setValue((int) compressionPercentage);
        progressBar.setString(String.format("%.2f%%", compressionPercentage));
    }


    //Kerchaten
    private HuffmanNode buildHuffmanTree(Map<Character, Integer> frequencyMap) {
        PriorityQueue<HuffmanNode> priorityQueue = new PriorityQueue<>();

        // Create leaf nodes for each character and add to the priority queue
        for (Map.Entry<Character, Integer> entry : frequencyMap.entrySet()) {
            priorityQueue.add(new HuffmanNode(entry.getKey(), entry.getValue()));
        }

        // Build the tree by combining the smallest nodes
        while (priorityQueue.size() > 1) {
            HuffmanNode left = priorityQueue.poll();
            HuffmanNode right = priorityQueue.poll();

            HuffmanNode merged = new HuffmanNode(left.getFrequency() + right.getFrequency(), left, right);
            priorityQueue.add(merged);
        }

        return priorityQueue.poll();  // Return the root of the tree
    }

    // Recursively generate Huffman codes
    private void generateCodes(HuffmanNode node, String code, Map<Character, String> huffmanCodes) {
        if (node == null) {
            return;
        }

        // Check if the node is a leaf using the isLeaf() method
        if (node.isLeaf()) {
            huffmanCodes.put(node.getCharacter(), code);
        }

        generateCodes(node.getLeft(), code + "0", huffmanCodes);
        generateCodes(node.getRight(), code + "1", huffmanCodes);
    }

    // Kerchaten
    private double calculateCompressionPercentage(int binaryLength, Map<Character, String> huffmanCodes, Map<Character, Integer> frequencyMap) {
        // Calculate the Huffman Length directly within this method
        int huffmanLength = 0;
        for (Map.Entry<Character, Integer> entry : frequencyMap.entrySet()) {
            // Use the getter method for getting the Huffman code length
            huffmanLength += huffmanCodes.get(entry.getKey()).length() * entry.getValue();
        }

        // Calculate and return the compression percentage
        return ((double) (binaryLength - huffmanLength) / binaryLength) * 100;
    }

    // Mabalot
    private void updateFrequencyTable(Map<Character, Integer> frequencyMap) {
        DefaultTableModel model = (DefaultTableModel) table.getModel();
        model.setRowCount(0);  // Clear the table
        Map<Character, String> huffmanCodes = new HashMap<>();
        generateCodes(root, "", huffmanCodes);
        for (Map.Entry<Character, Integer> frequencyMap, HuffmanNode root) {
            Character character = entry.getKey();
            Integer frequency = entry.getValue();
            String huffmanCode = huffmanCodes.get(character);
            model.addRow(new Object[]{character, frequency, huffmanCode});
        }
    }

    // Angcaway
    private String huffmanCodeConverter() {
        if (root == null) { // Checks if the Huffman tree has been initialized
            throw new IllegalStateException("Huffman Tree not initialized.");
        }

        code = inputField.getText();  // Huffman code input
        StringBuilder decodedText = new StringBuilder(); // Builds decoded text character by character
        HuffmanNode current = root;  // Start traversal from the root node

        for (char bit : code.toCharArray()) {  // Iterate over each character (bit) in the Huffman Code
            // Traverse left (0) or right (1) based on the bit
            current = (bit == '0') ? current.getLeft() : current.getRight();

            // If a leaf node is reached, append the character and reset traversal to the root
            if (current.isLeaf()) {
                decodedText.append(current.getCharacter());  // Append decoded character
                current = root;  // Reset to root after decoding a character
            }
        }

        return decodedText.toString();  // Return the decoded text
    }

    // Angcaway
    public void setRoot(HuffmanNode root) {
        this.root = root;
    }

     // Method to display the decoded text
    public void displayText(String text) {
        if (text.isEmpty()) {
            errorPrompt("No valid text to display.");
        } else {
            System.out.println("Decoded Text: " + text);
        }
    }

    // Method to display an error message
    public void errorPrompt(String message) {
        System.out.println("Error: " + message);
    }

    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(HuffmanCodeSimulator::new);
    }
}
