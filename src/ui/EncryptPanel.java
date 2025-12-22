package ui;

import crypto.AESService;
import crypto.CryptoService;
import file.FileProcessor;
import file.FolderScanner;
import util.AppException;
import util.KeyManager;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.io.File;
import java.util.List;

public class EncryptPanel extends JPanel {
    private JTextField inputFolderField;
    private JTextField outputFolderField;
    private JPasswordField passwordField;
    private JPasswordField confirmPasswordField;
    private JButton selectInputButton;
    private JButton selectOutputButton;
    private JButton encryptButton;
    private JButton generatePasswordButton;
    private JTextArea logArea;
    private JLabel fileCountLabel;
    private JCheckBox showPasswordCheckBox;

    private CryptoService cryptoService;
    private FolderScanner folderScanner;
    private FileProcessor fileProcessor;

    public EncryptPanel() {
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
        panel.setBorder(new TitledBorder("Input Folder"));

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
        panel.setBorder(new TitledBorder("Output Folder"));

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
        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));
        panel.setBorder(new TitledBorder("Encryption Password"));

        passwordField = new JPasswordField();
        confirmPasswordField = new JPasswordField();

        showPasswordCheckBox = new JCheckBox("Show Password");
        showPasswordCheckBox.addActionListener(e -> togglePasswordVisibility());

        generatePasswordButton = new JButton("Generate Strong Password");
        generatePasswordButton.addActionListener(e -> generatePassword());

        panel.add(new JLabel("Password:"));
        panel.add(passwordField);
        panel.add(new JLabel("Confirm:"));
        panel.add(confirmPasswordField);
        panel.add(showPasswordCheckBox);
        panel.add(generatePasswordButton);

        return panel;
    }

    private JPanel createActionSection() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER));

        encryptButton = new JButton("🔒 Encrypt Files");
        encryptButton.setFont(new Font("Arial", Font.BOLD, 14));
        encryptButton.setPreferredSize(new Dimension(200, 40));
        encryptButton.setBackground(new Color(76, 175, 80));
        encryptButton.setForeground(Color.WHITE);
        encryptButton.setFocusPainted(false);
        encryptButton.addActionListener(e -> encryptFiles());

        panel.add(encryptButton);

        return panel;
    }

    private JScrollPane createLogSection() {
        logArea = new JTextArea();
        logArea.setEditable(false);
        logArea.setFont(new Font("Consolas", Font.PLAIN, 12));
        logArea.setLineWrap(true);
        logArea.setWrapStyleWord(true);

        JScrollPane scrollPane = new JScrollPane(logArea);
        scrollPane.setBorder(new TitledBorder("Encryption Log"));
        scrollPane.setPreferredSize(new Dimension(750, 150));

        return scrollPane;
    }

    private void selectInputFolder() {
        JFileChooser chooser = new JFileChooser();
        chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
        chooser.setDialogTitle("Select Input Folder");

        int result = chooser.showOpenDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            File selectedFolder = chooser.getSelectedFile();
            inputFolderField.setText(selectedFolder.getAbsolutePath());

            try {
                List<File> files = folderScanner.scanFolder(selectedFolder);
                fileCountLabel.setText(files.size() + " files found");
                fileCountLabel.setForeground(new Color(76, 175, 80));
                log("✓ Scanned folder: " + files.size() + " files found");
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
            confirmPasswordField.setEchoChar((char) 0);
        } else {
            passwordField.setEchoChar('•');
            confirmPasswordField.setEchoChar('•');
        }
    }

    private void generatePassword() {
        String generatedPassword = KeyManager.generateRandomPassword(16);
        passwordField.setText(generatedPassword);
        confirmPasswordField.setText(generatedPassword);
        
        int response = JOptionPane.showConfirmDialog(
            this,
            "Generated Password: " + generatedPassword + "\n\nIMPORTANT: Save this password securely!\nYou will need it to decrypt your files.\n\nCopy to clipboard?",
            "Password Generated",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.INFORMATION_MESSAGE
        );
        
        if (response == JOptionPane.YES_OPTION) {
            Toolkit.getDefaultToolkit().getSystemClipboard()
                .setContents(new java.awt.datatransfer.StringSelection(generatedPassword), null);
            log("✓ Password copied to clipboard");
        }
    }

    private void encryptFiles() {
        // Validate inputs
        String inputPath = inputFolderField.getText();
        String outputPath = outputFolderField.getText();
        String password = new String(passwordField.getPassword());
        String confirmPassword = new String(confirmPasswordField.getPassword());

        if (inputPath.isEmpty()) {
            showError("Please select an input folder");
            return;
        }

        if (outputPath.isEmpty()) {
            showError("Please select an output folder");
            return;
        }

        if (password.isEmpty()) {
            showError("Please enter a password");
            return;
        }

        if (!password.equals(confirmPassword)) {
            showError("Passwords do not match!");
            return;
        }

        if (password.length() < 8) {
            showError("Password must be at least 8 characters long");
            return;
        }

        // Confirm action
        int confirm = JOptionPane.showConfirmDialog(
            this,
            "Encrypt all files in the selected folder?\n\nFiles: " + folderScanner.getFileCount(),
            "Confirm Encryption",
            JOptionPane.YES_NO_OPTION
        );

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        // Perform encryption
        encryptButton.setEnabled(false);
        log("\n=== Starting Encryption Process ===");

        SwingWorker<Void, String> worker = new SwingWorker<>() {
            @Override
            protected Void doInBackground() throws Exception {
                try {
                    File inputFolder = new File(inputPath);
                    File outputFolder = new File(outputPath);
                    List<File> files = folderScanner.scanFolder(inputFolder);

                    publish("Found " + files.size() + " files to encrypt");
                    
                    fileProcessor.encryptFiles(files, password, outputFolder);
                    
                    publish("✓ Encryption completed successfully!");
                    publish("✓ Encrypted files saved to: " + outputPath);
                } catch (Exception e) {
                    publish("✗ Encryption failed: " + e.getMessage());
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
                encryptButton.setEnabled(true);
                try {
                    get();
                    JOptionPane.showMessageDialog(
                        EncryptPanel.this,
                        "Files encrypted successfully!\n\nRemember your password to decrypt the files.",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE
                    );
                } catch (Exception e) {
                    showError("Encryption failed: " + e.getMessage());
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