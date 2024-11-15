import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.*;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class HuffmanCodeSimulator extends JFrame {
    private JTextField inputField;
    private JTable table;
    private JProgressBar progressBar;
    private JLabel binaryLabel, huffmanLabel, storageLabel;
    private HuffmanNode huffmanRoot;
    private JPanel treePanel;
    private CardLayout cLayout;
    private JPanel cPanel;
    JLabel resultLabel = new JLabel();

    public HuffmanCodeSimulator() {
        try {
            UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
        } catch (Exception e) {
            e.printStackTrace();
        }

        setTitle("Huffman Code Simulator");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(550, 450);

        resultLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        resultLabel.setPreferredSize(new Dimension(300, 30));

        // Initialize CardLayout and CardPanel
        cLayout = new CardLayout();
        cPanel = new JPanel(cLayout);

        // Menu Buttons
        JButton toMenuButton = createStyledButton(
                "Back to Menu",
                "BackToMenu", 
                e -> cLayout.show(cPanel, "Menu")  
        );

        JButton toStorageSavingsButton = createStyledButton(
                "Go to Storage Savings",
                "StorageSavings", 
                e -> cLayout.show(cPanel, "Storage Savings")  
        );

         JButton toConvertTextButton = createStyledButton(
                "Convert Text to Huffman Code",
                "ConvertTextToHuffmanCode",
                e -> cLayout.show(cPanel, "Convert Text to Huffman Code")
        );

        JButton toHuffmanTreeButton = createStyledButton(
                "View Huffman Tree",
                "HuffmanTree",
                e -> cLayout.show(cPanel, "Huffman Tree")
        );

        JButton toConvertHuffmanCodeButton = createStyledButton(
                "Convert Huffman Code to Text",
                "ConvertHuffmanCodeToText",
                e -> cLayout.show(cPanel, "Convert Huffman Code to Text")
        );

        

        // Create Menu Panel with navigation buttons
        JPanel menuPanel = createMenuPanel();
        // Add buttons to the button panel
        JPanel buttonPanel = (JPanel) menuPanel.getComponent(1);
        buttonPanel.add(toStorageSavingsButton);
        buttonPanel.add(toHuffmanTreeButton);
        buttonPanel.add(toConvertTextButton);
        buttonPanel.add(toConvertHuffmanToText);


        // Centered toMenuButton Panel
        JPanel backToMenuPanel = createMenuPanel();
        backToMenuPanel.setLayout(new FlowLayout(FlowLayout.CENTER));
        backToMenuPanel.add(toMenuButton);

        // Create Storage Savings Panel with a back button
        JPanel storageSavingsPanel = createStorageSavingsPanel();
        storageSavingsPanel.add(backToMenuPanel);

        //Consolacion
        JPanel convertTextPanel = createConvertTextPanel();
        convertTextPanel.add(backToMenuPanel);

        // Create huffman code conversion to text panel
        JPanel convertHuffmanCodeToTextPanel = createHuffmanCodeToText();
        convertHuffmanCodeToTextPanel.add(backToMenuPanel);

       // Create Huffman Tree Panel
        JPanel huffmanTreePanel = createHuffmanTreePanel();
        huffmanTreePanel.add(backToMenuPanel);

        // Add panels to the CardLayout panel
        cPanel.add(menuPanel, "Menu");
        cPanel.add(storageSavingsPanel, "Storage Savings");
        cPanel.add(huffmanTreePanel, "Huffman Tree");
        cPanel.add(convertTextPanel, "Convert Text to Huffman Code"); // consolacion
        cPanel.add(convertHuffmanCodeToTextPanel, "Convert Huffman Code to Text");
        

        add(cPanel);
        setLocationRelativeTo(null); // Center the window
        setVisible(true);
    }
    // Dummy Panel papatangal nalang if maayos na
    private JPanel createConvertHuffmanCode() {
        JPanel convertHuffmanCodePanel = new JPanel();
        convertHuffmanCodePanel.setBackground(new Color(245, 245, 245));
        convertHuffmanCodePanel.setLayout(new BoxLayout(convertHuffmanCodePanel, BoxLayout.Y_AXIS));
        convertHuffmanCodePanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Dummy Convert Huffman Code Button
        JButton convertHuffmanCodeButton = createStyledButton(
                "Convert Huffman Code",
                "ConvertHuffmanCode",
                e -> JOptionPane.showMessageDialog(this, "Convert Huffman Code button clicked!")
        );

        convertHuffmanCodePanel.add(convertHuffmanCodeButton);

        return convertHuffmanCodePanel;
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
        menuPanel.setLayout(new BorderLayout());  // Use BorderLayout for better control over components
        menuPanel.setBackground(new Color(245, 245, 245));  // Set a light background color
        menuPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Create and add the title label at the top
        JLabel titleLabel = new JLabel("Huffman Simulator", JLabel.CENTER);
        titleLabel.setFont(new Font("Oswald", Font.BOLD, 24));  // Set font for the title
        menuPanel.add(titleLabel, BorderLayout.NORTH);

        // Create a panel for the buttons and center them
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        menuPanel.add(buttonPanel, BorderLayout.CENTER);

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
        table = new JTable(new DefaultTableModel(new Object[]{"Character", "Frequency", "Huffman Tree"}, 0));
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

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        buttonPanel.setBackground(new Color(245, 245, 245));
        JButton toMenuButton = createStyledButton(
                "Back to Menu",
                "BackToMenu",
                e -> cLayout.show(cPanel, "Menu")
        );
        buttonPanel.add(toMenuButton);
        storageSavingsPanel.add(buttonPanel);
        return storageSavingsPanel;
    }

     // Consolacion
    private JPanel createConvertTextPanel() {
        JPanel convertTextPanel = new JPanel();
        convertTextPanel.setBackground(new Color(245, 245, 245));
        convertTextPanel.setLayout(new BoxLayout(convertTextPanel, BoxLayout.Y_AXIS));
        convertTextPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Input Field Panel
        JPanel inputPanel = new JPanel();
        inputPanel.setBackground(new Color(245, 245, 245));
        inputPanel.setLayout(new FlowLayout(FlowLayout.LEFT));

        JTextField convertTextField = new JTextField(20);
        convertTextField.setFont(new Font("Arial", Font.PLAIN, 14));

        JButton convertToHuffmanCodeButton = createStyledButton(
                "Convert to Huffman Code",
                "ConvertToHuffmanCode",
                e -> convertTextToHuffmanCode(convertTextField.getText())
        );

        inputPanel.add(new JLabel("Enter Text:"));
        inputPanel.add(convertTextField);
        inputPanel.add(convertToHuffmanCodeButton);
        convertTextPanel.add(inputPanel);

        // Result Panel to display the Huffman Code
        JPanel resultPanel = new JPanel();
        resultPanel.setBackground(new Color(245, 245, 245));
        resultPanel.setLayout(new BoxLayout(resultPanel, BoxLayout.Y_AXIS));
        resultPanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createEtchedBorder(), "Huffman Code",
                TitledBorder.CENTER, TitledBorder.TOP, new Font("Arial", Font.BOLD, 14),
                new Color(70, 130, 180))
        );

        JLabel resultLabel = new JLabel("Huffman Code: ");
        resultLabel.setFont(new Font("Arial", Font.PLAIN, 14));

        // This will show the Huffman code or an error message
        JLabel huffmanCodeResult = new JLabel("");
        huffmanCodeResult.setFont(new Font("Arial", Font.PLAIN, 14));

        resultPanel.add(resultLabel);
        resultPanel.add(huffmanCodeResult);
        convertTextPanel.add(resultPanel);

        return convertTextPanel;
    }

    //contreras
    private JPanel createHuffmanCodeToText() {
        JPanel huffmanToTextPanel = new JPanel();
        huffmanToTextPanel.setBackground(new Color(245, 245, 245));
        huffmanToTextPanel.setLayout(new BoxLayout(huffmanToTextPanel, BoxLayout.Y_AXIS));
        huffmanToTextPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Input Field Panel
        JPanel inputPanel = new JPanel();
        inputPanel.setBackground(new Color(245, 245, 245));
        inputPanel.setLayout(new FlowLayout(FlowLayout.LEFT));

        JTextField convertTextField = new JTextField(20);
        convertTextField.setFont(new Font("Arial", Font.PLAIN, 14));

        String huffmanCode = "";
        JButton convertButton = createStyledButton(
                "Convert to Text",
                "huffmanCodeConverter",
                e -> convertHuffmanCodeToText(huffmanCode)
        );

        inputPanel.add(new JLabel("Enter Huffman Code:"));
        inputPanel.add(convertTextField);
        inputPanel.add(convertButton);
        huffmanToTextPanel.add(inputPanel);

        // Result Panel to display the Huffman Code
        JPanel resultPanel = new JPanel();
        resultPanel.setBackground(new Color(245, 245, 245));
        resultPanel.setLayout(new BoxLayout(resultPanel, BoxLayout.Y_AXIS));
        resultPanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createEtchedBorder(), "Text",
                TitledBorder.CENTER, TitledBorder.TOP, new Font("Arial", Font.BOLD, 14),
                new Color(70, 130, 180))
        );

        JLabel resultLabel = new JLabel("Huffman Code: ");
        resultLabel.setFont(new Font("Arial", Font.PLAIN, 14));

        // This will show the textor an error message
        JLabel huffmanCodeResult = new JLabel("");
        huffmanCodeResult.setFont(new Font("Arial", Font.PLAIN, 14));

        resultPanel.add(resultLabel);
        resultPanel.add(huffmanCodeResult);
        huffmanToTextPanel.add(resultPanel);


        return huffmanToTextPanel;
    }

    // Angcaway
    private JPanel createHuffmanCodeToText() {
        JPanel convertTextPanel = new JPanel();
        convertTextPanel.setBackground(new Color(245, 245, 245));
        convertTextPanel.setLayout(new BoxLayout(convertTextPanel, BoxLayout.Y_AXIS));
        convertTextPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Create the input panel with a text field
        JPanel inputPanel = new JPanel();
        inputPanel.setBackground(new Color(245, 245, 245));
        inputPanel.setLayout(new FlowLayout(FlowLayout.LEFT));

        // Create a text field for the user to input the Huffman code
        JTextField convertTextField = new JTextField(20);
        convertTextField.setFont(new Font("Arial", Font.PLAIN, 14));

        // Create the Convert button
        JButton convertToTextButton = createStyledButton(
                "Convert to Text",
                "ConvertToText",
                e -> {
                    String huffmanCode = convertTextField.getText();
                    if (huffmanCode.trim().isEmpty()) {
                        JOptionPane.showMessageDialog(this, "Please enter a valid Huffman code.", "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    convertHuffmanToText(huffmanCode); // Call the method with the text from the input field
                }
        );

        
        // Contreras
    private boolean isValidHuffmanCode(String code) {
        // Manually defined valid Huffman codes for "hello"
        Set<String> validCodes = new HashSet<>(Arrays.asList("110", "101", "00", "111"));
        return validCodes.contains(code);
    }

        inputPanel.add(new JLabel("Enter Huffman Code:"));
        inputPanel.add(convertTextField);
        inputPanel.add(convertToTextButton);
        convertTextPanel.add(inputPanel);

        // Result Panel to display the decoded text
        JPanel resultPanel = new JPanel();
        resultPanel.setBackground(new Color(245, 245, 245));
        resultPanel.setLayout(new BoxLayout(resultPanel, BoxLayout.Y_AXIS));
        resultPanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createEtchedBorder(), "Decoded Text",
                TitledBorder.CENTER, TitledBorder.TOP, new Font("Arial", Font.BOLD, 14),
                new Color(70, 130, 180))
        );

        // Initialize the resultLabel directly
        resultLabel = new JLabel("");
        resultLabel.setFont(new Font("Arial", Font.PLAIN, 14));

        resultPanel.add(resultLabel);
        convertTextPanel.add(resultPanel);

        return convertTextPanel;
    }

    /**
     * Create a panel for drawing the Huffman tree
     * @return the panel for drawing the Huffman tree
     */
    private JPanel createHuffmanTreePanel() {
        JPanel huffmanTreePanel = new JPanel();
        huffmanTreePanel.setBackground(new Color(245, 245, 245));
        huffmanTreePanel.setLayout(new BoxLayout(huffmanTreePanel,
                BoxLayout.Y_AXIS));
        huffmanTreePanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10,
                10));
        // Add treePanel for drawing Huffman tree

        treePanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (huffmanRoot != null) {
                    drawTree(g, huffmanRoot, getWidth() / 2, 30, getWidth() /
                            4);
                }
            }
        };
        treePanel.setPreferredSize(new Dimension(600, 400));
        huffmanTreePanel.add(treePanel);
        return huffmanTreePanel;
    }

    // Kerchaten & Mabalot
    private void convertToHuffman() {
        String input = inputField.getText();
        Map<Character, Integer> frequencyMap = new HashMap<>();

        // Count frequency of each character
        for (char c : input.toCharArray()) {
            frequencyMap.put(c, frequencyMap.getOrDefault(c, 0) + 1);
        }

        // Build the Huffman Tree using HuffmanNode
        huffmanRoot = buildHuffmanTree(frequencyMap);

        // Generate Huffman codes
        Map<Character, String> huffmanCodes = new HashMap<>();
        generateCodes(huffmanRoot, "", huffmanCodes);

        // Calculate bit lengths and compression percentage
        int binaryLength = input.length() * 7; // 7 bits per character in ASCII
        double compressionPercentage = calculateCompressionPercentage(binaryLength, huffmanCodes, frequencyMap);

        // Update the frequency table
        updateFrequencyTable(frequencyMap, huffmanRoot);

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
        // Repaint the tree panel to show the Huffman tree
        treePanel.repaint();
    }

    /**
     * Draw the Huffman tree using the Graphics object
     *
     * @param g Graphics object
     * @param node HuffmanNode to draw
     * @param x x-coordinate of the node
     * @param y y-coordinate of the node
     * @param horizontalOffset horizontal offset between nodes
     */
    private void drawTree(Graphics g, HuffmanNode node, int x, int y, int
            horizontalOffset) {
        if (node != null) {
            g.drawOval(x, y, 30, 30); // Node as a circle
            g.drawString(node.getCharacter() + ":" + node.getFrequency(), x +
                    10, y + 20); // Label the node
    // Draw left child
            if (node.getLeft() != null) {
                g.drawLine(x + 15, y + 30, x - horizontalOffset + 15, y + 80);
    // Connect nodes
                drawTree(g, node.getLeft(), x - horizontalOffset, y + 80,
                        horizontalOffset / 2); // Recurse left
            }
    // Draw right child
            if (node.getRight() != null) {
                g.drawLine(x + 15, y + 30, x + horizontalOffset + 15, y + 80);
    // Connect nodes
                drawTree(g, node.getRight(), x + horizontalOffset, y + 80,
                        horizontalOffset / 2); // Recurse right
            }
        }
    }
    private HuffmanNode buildHuffmanTree(Map<Character, Integer> frequencyMap) {
        PriorityQueue<HuffmanNode> priorityQueue = new PriorityQueue<>();
    // Create leaf nodes for each character and add to the priority queue
        for (Map.Entry<Character, Integer> entry : frequencyMap.entrySet()) {
            priorityQueue.add(new HuffmanNode(entry.getKey(),
                    entry.getValue()));
        }
    // Build the tree by combining the smallest nodes
        while (priorityQueue.size() > 1) {
            HuffmanNode left = priorityQueue.poll();
            HuffmanNode right = priorityQueue.poll();
            HuffmanNode merged = new HuffmanNode(left.getFrequency() +
                    right.getFrequency(), left, right);
            priorityQueue.add(merged);
        }
        return priorityQueue.poll(); // Return the root of the tree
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
    private double calculateCompressionPercentage(int binaryLength,
                                                  Map<Character, String> huffmanCodes, Map<Character, Integer> frequencyMap) {
    // Calculate the Huffman Length directly within this method
        int huffmanLength = 0;
        for (Map.Entry<Character, Integer> entry : frequencyMap.entrySet()) {
    // Use the getter method for getting the Huffman code length
            huffmanLength += huffmanCodes.get(entry.getKey()).length() *
                    entry.getValue();
        }
    // Calculate and return the compression percentage
        return ((double) (binaryLength - huffmanLength) / binaryLength) * 100;
    }

    // Mabalot
    private void updateFrequencyTable(Map<Character, Integer> frequencyMap, HuffmanNode root) {
        DefaultTableModel model = (DefaultTableModel) table.getModel();
        model.setRowCount(0);  // Clear the table
        Map<Character, String> huffmanCodes = new HashMap<>();
        generateCodes(root, "", huffmanCodes);
        for (Map.Entry<Character, Integer> entry : frequencyMap.entrySet()) {
            Character character = entry.getKey();
            Integer frequency = entry.getValue();
            String huffmanCode = huffmanCodes.get(character);
            model.addRow(new Object[]{character, frequency, huffmanCode});
        }
    }

     // Garcia
    private void convertTextToHuffmanCode(String inputText) {
        // Check if the input text is null or empty
        if (inputText == null || inputText.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Invalid input! Please enter some text.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Check if all characters in the input are valid ASCII characters (0 to 127)
        for (char c : inputText.toCharArray()) {
            if ((int) c > 127) { // ASCII character codes are from 0 to 127
                JOptionPane.showMessageDialog(this, "Invalid input! Only ASCII characters are allowed.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
        }

        // Map to hold character frequencies
        Map<Character, Integer> frequencyMap = new HashMap<>();

        // Count frequency of each character
        for (char c : inputText.toCharArray()) {
            frequencyMap.put(c, frequencyMap.getOrDefault(c, 0) + 1);
        }

        // Build the Huffman tree
        HuffmanNode root = buildHuffmanTree(frequencyMap);

        // Generate Huffman codes
        Map<Character, String> huffmanCodes = new HashMap<>();
        generateCodes(root, "", huffmanCodes);

        // Create a string representing the Huffman code for each character
        StringBuilder huffmanCodeResult = new StringBuilder();
        for (char c : inputText.toCharArray()) {
            huffmanCodeResult.append(huffmanCodes.get(c)).append(" ");
        }

        // Display the Huffman code result
        JLabel resultLabel = (JLabel) ((JPanel) ((JPanel) cPanel.getComponent(3)).getComponent(1)).getComponent(1);
        resultLabel.setText(huffmanCodeResult.toString());
    }

    // Angcaway
    private void convertHuffmanToText(String huffmanCode) {

        // Check if the input Huffman code is null or empty
        if (huffmanCode == null || huffmanCode.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Invalid input! Please enter a Huffman code.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Initialize the Huffman code map for the word "hello"
        Map<String, Character> huffmanCodeMap = new HashMap<>();
        huffmanCodeMap.put("110", 'h');
        huffmanCodeMap.put("101", 'e');
        huffmanCodeMap.put("00", 'l');
        huffmanCodeMap.put("111", 'o');

        // List to store the decoded characters
        StringBuilder decodedText = new StringBuilder();

        // Process the input string and try to decode it
        int i = 0;
        while (i < huffmanCode.length()) {
            // Try matching 3-bit code
            if (i + 3 <= huffmanCode.length() && isValidHuffmanCode(huffmanCode.substring(i, i + 3))) {
                String code = huffmanCode.substring(i, i + 3);
                decodedText.append(huffmanCodeMap.get(code)); // Add decoded character
                i += 3; // Move the index by 3 (since we just decoded a 3-bit segment)
            }
            // Try matching 2-bit code if 3-bit doesn't match
            else if (i + 2 <= huffmanCode.length() && isValidHuffmanCode(huffmanCode.substring(i, i + 2))) {
                String code = huffmanCode.substring(i, i + 2);
                decodedText.append(huffmanCodeMap.get(code)); // Add decoded character
                i += 2; // Move the index by 2 (since we decoded a 2-bit segment)
            }
            else {
                // If we cannot find a valid code, show an error message and stop decoding
                JOptionPane.showMessageDialog(this, "Invalid Huffman code segment: " + huffmanCode.substring(i, Math.min(i + 3, huffmanCode.length())), "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
        }

        // Ensure the result label is updated correctly
        if (resultLabel != null) {
            resultLabel.setText(decodedText.toString());
        } else {
            System.out.println("Result label is null");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(HuffmanCodeSimulator::new);
    }
}