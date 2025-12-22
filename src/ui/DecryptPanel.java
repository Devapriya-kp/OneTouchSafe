package ui;

import crypto.AESService;
import crypto.CryptoService;
import file.FileProcessor;
import file.FolderScanner;
import util.AppException;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.io.File;
import java.util.List;

public class DecryptPanel extends JPanel {
    private JTextField inputFolderField;
    private JTextField outputFolderField;
    private JPasswordField passwordField;
    private JButton selectInputButton;
    private JButton selectOutputButton;
    private JButton decryptButton;
    private JTextArea logArea;
    private JLabel fileCountLabel;
    private JCheckBox showPasswordCheckBox;

    private CryptoService cryptoService;
    private FolderScanner folderScanner;
    private FileProcessor fileProcessor;

    public DecryptPanel() {
        cryptoService = new AESService();
        folderScanner = new FolderScanner();
        fileProcessor = new FileProcessor(cryptoService);

        setLayout(new BorderLayout(10, 10));
        setBorder(new EmptyBorder(20, 20, 20, 20));

        initializeComponents();
    }

    private void initializeComponents() {
        // Main panel with sections
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));

        // Input section
        mainPanel.add(createInputSection());
        mainPanel.add(Box.createVerticalStrut(15));

        // Output section
        mainPanel.add(createOutputSection());
        mainPanel.add(Box.createVerticalStrut(15));

        // Password section
        mainPanel.add(createPasswordSection());
        mainPanel.add(Box.createVerticalStrut(15));

        // Action button
        mainPanel.add(createActionSection());

        // Log section
        JScrollPane logScrollPane = createLogSection();

        // Add to main layout
        add(mainPanel, BorderLayout.NORTH);
        add(logScrollPane, BorderLayout.CENTER);
    }

    private JPanel createInputSection() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(new TitledBorder("Encrypted Files Folder"));

        inputFolderField = new JTextField();
        inputFolderField.setEditable(false);
        inputFolderField.setFont(new Font("Monospaced", Font.PLAIN, 12));

        selectInputButton = new JButton("Browse...");
        selectInputButton.addActionListener(e -> selectInputFolder());

        fileCountLabel = new JLabel("No folder selected");
        fileCountLabel.setFont(new Font("Arial", Font.ITALIC, 11));
        fileCountLabel.setForeground(Color.GRAY);

        JPanel buttonPanel = new JPanel(new BorderLayout());
        buttonPanel.add(selectInputButton, BorderLayout.NORTH);
        buttonPanel.add(fileCountLabel, BorderLayout.SOUTH);

        panel.add(inputFolderField, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.EAST);

        return panel;
    }

    private JPanel createOutputSection() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(new TitledBorder("Output Folder (Decrypted Files)"));

        outputFolderField = new JTextField();
        outputFolderField.setEditable(false);
        outputFolderField.setFont(new Font("Monospaced", Font.PLAIN, 12));

        selectOutputButton = new JButton("Browse...");
        selectOutputButton.addActionListener(e -> selectOutputFolder());

        panel.add(outputFolderField, BorderLayout.CENTER);
        panel.add(selectOutputButton, BorderLayout.EAST);

        return panel;
    }

    private JPanel createPasswordSection() {
        JPanel panel = new JPanel(new GridLayout(2, 2, 10, 10));
        panel.setBorder(new TitledBorder("Decryption Password"));

        passwordField = new JPasswordField();

        showPasswordCheckBox = new JCheckBox("Show Password");
        showPasswordCheckBox.addActionListener(e -> togglePasswordVisibility());

        panel.add(new JLabel("Password:"));
        panel.add(passwordField);
        panel.add(new JLabel(""));
        panel.add(showPasswordCheckBox);

        return panel;
    }

    private JPanel createActionSection() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER));

        decryptButton = new JButton("🔓 Decrypt Files");
        decryptButton.setFont(new Font("Arial", Font.BOLD, 14));
        decryptButton.setPreferredSize(new Dimension(200, 40));
        decryptButton.setBackground(new Color(33, 150, 243));
        decryptButton.setForeground(Color.WHITE);
        decryptButton.setFocusPainted(false);
        decryptButton.addActionListener(e -> decryptFiles());

        panel.add(decryptButton);

        return panel;
    }

    private JScrollPane createLogSection() {
        logArea = new JTextArea();
        logArea.setEditable(false);
        logArea.setFont(new Font("Consolas", Font.PLAIN, 12));
        logArea.setLineWrap(true);
        logArea.setWrapStyleWord(true);

        JScrollPane scrollPane = new JScrollPane(logArea);
        scrollPane.setBorder(new TitledBorder("Decryption Log"));
        scrollPane.setPreferredSize(new Dimension(750, 150));

        return scrollPane;
    }

    private void selectInputFolder() {
        JFileChooser chooser = new JFileChooser();
        chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
        chooser.setDialogTitle("Select Encrypted Files Folder");

        int result = chooser.showOpenDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            File selectedFolder = chooser.getSelectedFile();
            inputFolderField.setText(selectedFolder.getAbsolutePath());

            try {
                List<File> files = folderScanner.scanFolder(selectedFolder);
                // Filter for .enc files
                long encFiles = files.stream()
                    .filter(f -> f.getName().endsWith(".enc"))
                    .count();
                
                fileCountLabel.setText(encFiles + " encrypted files found");
                fileCountLabel.setForeground(new Color(33, 150, 243));
                log("✓ Scanned folder: " + encFiles + " encrypted files found");
            } catch (AppException e) {
                fileCountLabel.setText("Error scanning folder");
                fileCountLabel.setForeground(Color.RED);
                log("✗ Error: " + e.getMessage());
            }
        }
    }

    private void selectOutputFolder() {
        JFileChooser chooser = new JFileChooser();
        chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
        chooser.setDialogTitle("Select Output Folder");

        int result = chooser.showOpenDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            outputFolderField.setText(chooser.getSelectedFile().getAbsolutePath());
            log("✓ Output folder selected");
        }
    }

    private void togglePasswordVisibility() {
        if (showPasswordCheckBox.isSelected()) {
            passwordField.setEchoChar((char) 0);
        } else {
            passwordField.setEchoChar('•');
        }
    }

    private void decryptFiles() {
        // Validate inputs
        String inputPath = inputFolderField.getText();
        String outputPath = outputFolderField.getText();
        String password = new String(passwordField.getPassword());

        if (inputPath.isEmpty()) {
            showError("Please select an input folder with encrypted files");
            return;
        }

        if (outputPath.isEmpty()) {
            showError("Please select an output folder");
            return;
        }

        if (password.isEmpty()) {
            showError("Please enter the decryption password");
            return;
        }

        // Confirm action
        int confirm = JOptionPane.showConfirmDialog(
            this,
            "Decrypt all encrypted files in the selected folder?",
            "Confirm Decryption",
            JOptionPane.YES_NO_OPTION
        );

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        // Perform decryption
        decryptButton.setEnabled(false);
        log("\n=== Starting Decryption Process ===");

        SwingWorker<Void, String> worker = new SwingWorker<>() {
            @Override
            protected Void doInBackground() throws Exception {
                try {
                    File inputFolder = new File(inputPath);
                    File outputFolder = new File(outputPath);
                    List<File> files = folderScanner.scanFolder(inputFolder);
                    
                    // Filter encrypted files
                    List<File> encryptedFiles = files.stream()
                        .filter(f -> f.getName().endsWith(".enc"))
                        .toList();

                    if (encryptedFiles.isEmpty()) {
                        publish("⚠ No encrypted files (.enc) found in the selected folder");
                        throw new AppException("No encrypted files found");
                    }

                    publish("Found " + encryptedFiles.size() + " encrypted files");
                    
                    fileProcessor.decryptFiles(encryptedFiles, password, outputFolder);
                    
                    publish("✓ Decryption completed successfully!");
                    publish("✓ Decrypted files saved to: " + outputPath);
                } catch (Exception e) {
                    publish("✗ Decryption failed: " + e.getMessage());
                    throw e;
                }
                return null;
            }

            @Override
            protected void process(List<String> chunks) {
                for (String message : chunks) {
                    log(message);
                }
            }

            @Override
            protected void done() {
                decryptButton.setEnabled(true);
                try {
                    get();
                    JOptionPane.showMessageDialog(
                        DecryptPanel.this,
                        "Files decrypted successfully!",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE
                    );
                } catch (Exception e) {
                    String errorMsg = e.getCause() != null ? e.getCause().getMessage() : e.getMessage();
                    if (errorMsg.contains("Wrong password")) {
                        showError("Incorrect password! Please try again.");
                    } else {
                        showError("Decryption failed: " + errorMsg);
                    }
                }
            }
        };

        worker.execute();
    }

    private void log(String message) {
        logArea.append(message + "\n");
        logArea.setCaretPosition(logArea.getDocument().getLength());
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
        log("✗ Error: " + message);
    }
}