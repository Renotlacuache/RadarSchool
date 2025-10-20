package com.renotlacuache.test;

import javax.swing.*;
import java.awt.*;

/**
 *
 * @author Axel
 */
public class CardPanel extends JPanel {

    public CardPanel(String title, int value, Color accentColor, String iconPath) {
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);
        setPreferredSize(new Dimension(140, 90));

        // Lado de color
        JPanel colorStrip = new JPanel();
        colorStrip.setBackground(accentColor);
        colorStrip.setPreferredSize(new Dimension(4, 0));
        add(colorStrip, BorderLayout.WEST);

        // Contenido
        JPanel content = new JPanel(new BorderLayout());
        content.setBackground(Color.WHITE);

        JLabel titleLabel = new JLabel(title.toUpperCase());
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 11));
        titleLabel.setForeground(accentColor);
        content.add(titleLabel, BorderLayout.NORTH);

        // 👉 Aquí el cambio importante
        JLabel iconLabel = new JLabel();
        iconLabel.setHorizontalAlignment(SwingConstants.CENTER);
        try {
            iconLabel.setIcon(new ImageIcon(getClass().getResource(iconPath)));
        } catch (Exception e) {
            iconLabel.setText("❌");
        }
        content.add(iconLabel, BorderLayout.CENTER);

        JLabel valueLabel = new JLabel(String.valueOf(value));
        valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        valueLabel.setForeground(Color.DARK_GRAY);
        content.add(valueLabel, BorderLayout.SOUTH);

        add(content, BorderLayout.CENTER);
    }
}
