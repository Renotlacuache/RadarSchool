package com.renotlacuache.test;

import javax.swing.*;
import java.awt.*;

/**
 * 
 * @author Axel
 */
public class CardPanelDeprecated extends JPanel {

    private JLabel titleLabel;
    private JLabel iconLabel;
    private JLabel valueLabel;

    public CardPanelDeprecated(String title, int value, Color accentColor, Icon icon) {
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(230, 230, 230)),
                BorderFactory.createEmptyBorder(10, 15, 10, 15)
        ));
        setPreferredSize(new Dimension(140, 90));
        setOpaque(true);

        // Línea de color lateral
        JPanel colorStrip = new JPanel();
        colorStrip.setBackground(accentColor);
        colorStrip.setPreferredSize(new Dimension(4, 0));
        add(colorStrip, BorderLayout.WEST);

        // Panel interno de contenido
        JPanel content = new JPanel();
        content.setBackground(Color.WHITE);
        content.setLayout(new BorderLayout());

        // Título
        titleLabel = new JLabel(title.toUpperCase());
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 11));
        titleLabel.setForeground(accentColor);
        titleLabel.setHorizontalAlignment(SwingConstants.LEFT);
        content.add(titleLabel, BorderLayout.NORTH);

        // Icono (centrado)
        iconLabel = new JLabel(icon);
        iconLabel.setHorizontalAlignment(SwingConstants.CENTER);
        iconLabel.setForeground(new Color(180, 180, 180));
        iconLabel.setBorder(BorderFactory.createEmptyBorder(5, 0, 0, 0));
        content.add(iconLabel, BorderLayout.CENTER);

        // Número
        valueLabel = new JLabel(String.valueOf(value));
        valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        valueLabel.setHorizontalAlignment(SwingConstants.LEFT);
        valueLabel.setForeground(new Color(40, 40, 40));
        content.add(valueLabel, BorderLayout.SOUTH);

        add(content, BorderLayout.CENTER);

        // Sombra simulada
        setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 1, 3, 3, new Color(230, 230, 230)),
                BorderFactory.createEmptyBorder(5, 5, 5, 5)
        ));
    }
}