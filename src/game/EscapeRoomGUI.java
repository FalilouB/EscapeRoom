package game;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class EscapeRoomGUI extends JFrame {
    private JTextField inputField;
    private JTextArea outputArea;
    private JLabel roomNameLabel;
    private JTextArea roomDescriptionArea;

    public EscapeRoomGUI() {
        setTitle("Escape Room Game");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Center the window

        // Top panel for room name and description
        JPanel topPanel = new JPanel();
        topPanel.setLayout(new BorderLayout());

        roomNameLabel = new JLabel("Area: The Mysterious Mansion");
        roomNameLabel.setFont(new Font("Arial", Font.BOLD, 18));
        roomNameLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        roomDescriptionArea = new JTextArea("You find yourself in a dusty old Mansion, cracks line the walls.");
        roomDescriptionArea.setWrapStyleWord(true);
        roomDescriptionArea.setLineWrap(true);
        roomDescriptionArea.setEditable(false);
        roomDescriptionArea.setBackground(new Color(240, 240, 240));
        roomDescriptionArea.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));

        topPanel.add(roomNameLabel, BorderLayout.NORTH);
        topPanel.add(roomDescriptionArea, BorderLayout.CENTER);

        // Output area (center)
        outputArea = new JTextArea();
        outputArea.setEditable(false);
        outputArea.setLineWrap(true);
        outputArea.setWrapStyleWord(true);
        JScrollPane outputScroll = new JScrollPane(outputArea);

        // Input field (bottom)
        inputField = new JTextField();
        inputField.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String input = inputField.getText();
                processCommand(input);
                inputField.setText("");
            }
        });

        // Add components to frame
        add(topPanel, BorderLayout.NORTH);
        add(outputScroll, BorderLayout.CENTER);
        add(inputField, BorderLayout.SOUTH);
    }
    
    public void print(String text) {
    	outputArea.append(text + "\n");
    }

    private void processCommand(String command) {
    	Game.processCommand(command);
    }
  
    
/*    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            EscapeRoomGUI gui = new EscapeRoomGUI();
            gui.setVisible(true);
        });
    }
*/
}