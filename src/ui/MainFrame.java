package ui;

import file.FolderScanner;
import crypto.AESService;
import util.AppException;

import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.util.List;

public class MainFrame extends JFrame {

    private static final String PASSWORD = "demo-password"; // for viva/demo

    public MainFrame() {
        setTitle("OneTouchSafe");
        setSize(500, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel title = new JLabel("OneTouchSafe - Secure Folder Encryption", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 16));

        JButton encryptBtn = new JButton("Encrypt Folder");
        JButton decryptBtn = new JButton("Decrypt Folder");

        JPanel panel = new JPanel();
        panel.add(encryptBtn);
        panel.add(decryptBtn);

        setLayout(new BorderLayout());
        add(title, BorderLayout.NORTH);
        add(panel, BorderLayout.CENTER);

        encryptBtn.addActionListener(e -> processFolder(true));
        decryptBtn.addActionListener(e -> processFolder(false));
    }

    private void processFolder(boolean encrypt) {
        try {
            JFileChooser chooser = new JFileChooser();
            chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);

            int result = chooser.showOpenDialog(this);
            if (result != JFileChooser.APPROVE_OPTION) return;

            File folder = chooser.getSelectedFile();

            FolderScanner scanner = new FolderScanner();
            List<File> files = scanner.scanFolder(folder);

            AESService aes = new AESService();

            for (File file : files) {
                if (encrypt) {
                    File encrypted = new File(file.getAbsolutePath() + ".enc");
                    aes.encryptFile(file, encrypted, PASSWORD);
                } else {
                    if (!file.getName().endsWith(".enc")) continue;

                    File decrypted = new File(
                            file.getParent(),
                            file.getName().replace(".enc", "")
                    );
                    aes.decryptFile(file, decrypted, PASSWORD);
                }
            }

            JOptionPane.showMessageDialog(
                    this,
                    (encrypt ? "Encryption" : "Decryption") +
                            " completed.\nFiles processed: " + files.size(),
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );

        } catch (AppException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Unexpected error occurred", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
