package ui;

import java.awt.*;
import javax.swing.*;
import ui.widgets.*;

import theme.*;


public class MainWindow extends JFrame {
    private JPanel mainPanel;

    public MainWindow() {
        setTitle("Theme Selector App");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);



        mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());

        
        ThemeSelectorWidget themeSelectorWidget = new ThemeSelectorWidget();
        mainPanel.add(themeSelectorWidget, BorderLayout.EAST);
        
        setContentPane(mainPanel);
        setPreferredSize(new Dimension(600, 400));

        mainPanel.setBackground(Color.darkGray);
        mainPanel.setForeground(Color.white);

        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void applyTheme() {
        ThemeManager themeManager = ThemeManager.getInstance();
        String currentTheme = themeManager.getCurrentTheme();

        if ("dark".equals(currentTheme)) {
            mainPanel.setBackground(Color.darkGray);
            mainPanel.setForeground(Color.white);
        } else if ("light".equals(currentTheme)) {
            mainPanel.setBackground(Color.white);
            mainPanel.setForeground(Color.black);
        }

        SwingUtilities.updateComponentTreeUI(this);
    }
}
