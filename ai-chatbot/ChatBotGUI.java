import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ChatBotGUI {
    private JFrame frame;
    private JTextArea chatArea;
    private JTextField inputField;
    private JButton sendButton;
    private JButton clearButton;
    private ChatBot chatBot;

    public ChatBotGUI() {
        chatBot = new ChatBot();

        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            // Ignore, fallback to default Look and Feel
        }

        initializeUI();
    }

    private void initializeUI() {
        frame = new JFrame("AI ChatBot");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 700);
        frame.setLayout(new BorderLayout());

        // Chat Display Area
        chatArea = new JTextArea();
        chatArea.setEditable(false);
        chatArea.setLineWrap(true);
        chatArea.setWrapStyleWord(true);
        chatArea.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        chatArea.setMargin(new Insets(10, 10, 10, 10));

        JScrollPane scrollPane = new JScrollPane(chatArea);
        scrollPane.setBorder(BorderFactory.createCompoundBorder(
                new EmptyBorder(10, 10, 10, 10),
                BorderFactory.createLineBorder(Color.LIGHT_GRAY)
        ));
        frame.add(scrollPane, BorderLayout.CENTER);

        // Bottom Panel (Input Field and Buttons)
        JPanel bottomPanel = new JPanel();
        bottomPanel.setLayout(new BorderLayout(10, 10));
        bottomPanel.setBorder(new EmptyBorder(0, 10, 10, 10));

        inputField = new JTextField();
        inputField.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        sendButton = new JButton("Send");
        sendButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        clearButton = new JButton("Clear Chat");
        clearButton.setFont(new Font("Segoe UI", Font.BOLD, 14));

        buttonPanel.add(sendButton);
        buttonPanel.add(clearButton);

        bottomPanel.add(inputField, BorderLayout.CENTER);
        bottomPanel.add(buttonPanel, BorderLayout.EAST);

        frame.add(bottomPanel, BorderLayout.SOUTH);

        // Event Listeners
        ActionListener sendAction = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                sendMessage();
            }
        };

        sendButton.addActionListener(sendAction);
        inputField.addActionListener(sendAction); // Allows pressing "Enter" to send message

        clearButton.addActionListener(e -> chatArea.setText(""));

        // Initial Greeting Message
        appendMessage("Bot", "Hello! I am the University AI ChatBot. Ask me about courses, fees, admissions, placements, etc.");

        frame.setLocationRelativeTo(null); // Center on screen
        frame.setVisible(true);
    }

    private void sendMessage() {
        String input = inputField.getText().trim();
        if (input.isEmpty()) {
            return;
        }

        // Add user message to chat area
        appendMessage("You", input);
        inputField.setText("");

        // Process message and get response from ChatBot
        String response = chatBot.getResponse(input);
        
        // Add bot response to chat area
        appendMessage("Bot", response);
    }

    private void appendMessage(String sender, String message) {
        chatArea.append(sender + ": " + message + "\n\n");
        // Auto-scroll to the bottom
        chatArea.setCaretPosition(chatArea.getDocument().getLength());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(ChatBotGUI::new);
    }
}
