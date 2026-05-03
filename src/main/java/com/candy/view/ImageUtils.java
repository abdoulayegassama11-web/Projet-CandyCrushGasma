package com.candy.view;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.*;
import java.awt.image.BufferedImage;

public class ImageUtils {
    public static ImageIcon createCandyIcon(Color baseColor, int type) {
        int size = 65; // Légèrement plus grand pour mieux voir les formes
        BufferedImage img = new BufferedImage(size, size, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2 = img.createGraphics();

        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // 1. Ombre portée adaptée à la forme
        g2.setColor(new Color(0, 0, 0, 40));
        drawShape(g2, type, 8, 11, size - 16);

        // 2. Corps du bonbon avec dégradé
        GradientPaint gp = new GradientPaint(0, 0, baseColor.brighter(), 0, size, baseColor.darker());
        g2.setPaint(gp);
        drawShape(g2, type, 5, 5, size - 15);

        // 3. Reflet brillant (Glossy)
        g2.setPaint(new Color(255, 255, 255, 120));
        g2.fill(new Ellipse2D.Double(15, 10, size - 35, 12));

        g2.dispose();
        return new ImageIcon(img);
    }

    // Méthode interne pour dessiner la forme selon le type
    private static void drawShape(Graphics2D g2, int type, int x, int y, int s) {
        switch (type) {
            case 0 -> g2.fillOval(x, y, s, s); // Cercle
            case 1 -> g2.fillRect(x, y, s, s); // Carré
            case 2 -> { // Losange
                Path2D p = new Path2D.Double();
                p.moveTo(x + s/2.0, y);
                p.lineTo(x + s, y + s/2.0);
                p.lineTo(x + s/2.0, y + s);
                p.lineTo(x, y + s/2.0);
                p.closePath();
                g2.fill(p);
            }
            case 3 -> g2.fillRoundRect(x, y, s, s, 25, 25); // Carré arrondi
            case 4 -> { // Triangle / Goutte
                Path2D p = new Path2D.Double();
                p.moveTo(x + s/2.0, y);
                p.lineTo(x + s, y + s);
                p.lineTo(x, y + s);
                p.closePath();
                g2.fill(p);
            }
            default -> g2.fillOval(x, y, s, s);
        }
    }
}