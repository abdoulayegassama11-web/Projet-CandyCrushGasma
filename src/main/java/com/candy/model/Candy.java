package com.candy.model;

import com.candy.view.ImageUtils;
import javax.swing.ImageIcon;
import java.awt.Color;

public class Candy {
    private int type;
    private Color color;
    private ImageIcon icon;

    public Candy(int type) {
        this.type = type;
        this.color = assignColor(type);
        // Ajout du paramètre 'type' pour varier la forme
        this.icon = ImageUtils.createCandyIcon(this.color, this.type);
    }

    private Color assignColor(int type) {
        return switch (type) {
            case 0 -> new Color(255, 60, 60);
            case 1 -> new Color(60, 160, 255);
            case 2 -> new Color(100, 255, 100);
            case 3 -> new Color(255, 230, 50);
            case 4 -> new Color(220, 100, 255);
            default -> new Color(255, 160, 50);
        };
    }

    public int getType() { return type; }
    public ImageIcon getIcon() { return icon; }
    public Color getColor() { return color; }
}