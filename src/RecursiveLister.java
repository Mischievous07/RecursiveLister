import javax.swing.*;
import java.awt.*;
import java.io.File;

public class RecursiveLister extends JFrame {

    private JTextArea textArea;
    private JButton startButton;
    private JButton quitButton;

    public RecursiveLister() {
        super("Recursive Lister");

        // ---- GUI SETUP ----
        JLabel titleLabel = new JLabel("Recursive File Lister", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));

        textArea = new JTextArea();
        textArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(textArea);

        startButton = new JButton("Start");
        quitButton = new JButton("Quit");

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(startButton);
        buttonPanel.add(quitButton);

        // Layout
        setLayout(new BorderLayout());
        add(titleLabel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        // ---- BUTTON EVENTS ----

        // Start button: choose directory & list files recursively
        startButton.addActionListener(e -> chooseAndListDirectory());

        // Quit button: exit program
        quitButton.addActionListener(e -> System.exit(0));

        // Frame settings
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    // Open JFileChooser and only allow directories
    private void chooseAndListDirectory() {
        JFileChooser chooser = new JFileChooser();
        chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);

        int result = chooser.showOpenDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            File selectedDir = chooser.getSelectedFile();
            textArea.setText("");   // Clear previous output
            listFilesRecursive(selectedDir);
        }
    }

    // Recursive function to list all files and subdirectories
    private void listFilesRecursive(File dir) {
        File[] files = dir.listFiles();
        if (files == null) return;

        for (File f : files) {
            textArea.append(f.getAbsolutePath() + "\n");
            if (f.isDirectory()) {
                listFilesRecursive(f); // RECURSION
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(RecursiveLister::new);
    }
}
