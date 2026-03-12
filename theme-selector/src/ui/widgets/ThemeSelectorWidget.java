package ui.widgets;

import java.awt.*;
import javax.swing.*;
import theme.*;
import ui.MainWindow;


public class ThemeSelectorWidget extends JPanel {
  
    public ThemeSelectorWidget() {
        this.setPreferredSize(new Dimension(200, 70));

        JLabel label = new JLabel("Theme Selector");
        label.setHorizontalAlignment(SwingConstants.CENTER);

        JComboBox<String> themeComboBox = new JComboBox<>(new String[] {"light", "dark"});
        themeComboBox.setSelectedItem("dark");

        themeComboBox.addActionListener(e -> {
            String selectedTheme = (String) themeComboBox.getSelectedItem();
            
            // Get the singleton instance of ThemeManager
            ThemeManager themeManager = ThemeManager.getInstance();
            
            // Update the current theme in the ThemeManager
            themeManager.setCurrentTheme(selectedTheme);

            Window window = SwingUtilities.getWindowAncestor(this);
            if (window instanceof MainWindow) {
                ((MainWindow) window).applyTheme();
            }

            System.out.println("Selected Theme: " + selectedTheme);
        });


        this.add(label);
        this.add(themeComboBox);
    }

}
