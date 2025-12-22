MainFrame.java:
package ui;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {
    private JTabbedPane tabbedPane;
    private EncryptPanel encryptPanel;
    private DecryptPanel decryptPanel;

    public MainFrame() {
        initializeFrame();
        initializeComponents();
    }

    private void initializeFrame() {
        setTitle("File Encryption System - AES");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
    }

    private void initializeComponents() {
        // Create tabbed pane
        tabbedPane = new JTabbedPane();
        
        // Create panels
        encryptPanel = new EncryptPanel();
        decryptPanel = new DecryptPanel();
        
        // Add tabs
        tabbedPane.addTab("Encrypt Files", createIconLabel("🔒"), encryptPanel);
        tabbedPane.addTab("Decrypt Files", createIconLabel("🔓"), decryptPanel);
        
        // Set font for tabs
        tabbedPane.setFont(new Font("Arial", Font.BOLD, 14));
        
        // Add to frame
        add(tabbedPane, BorderLayout.CENTER);
        
        // Add footer
        JPanel footerPanel = new JPanel();
        footerPanel.setBackground(new Color(240, 240, 240));
        JLabel footerLabel = new JLabel("AES-256 Encryption System | Secure File Protection");
        footerLabel.setFont(new Font("Arial", Font.ITALIC, 11));
        footerLabel.setForeground(Color.GRAY);
        footerPanel.add(footerLabel);
        add(footerPanel, BorderLayout.SOUTH);
    }

    private JLabel createIconLabel(String icon) {
        JLabel label = new JLabel(icon);
        label.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 16));
        return label;
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        SwingUtilities.invokeLater(() -> {
            MainFrame frame = new MainFrame();
            frame.setVisible(true);
        });
    }
}