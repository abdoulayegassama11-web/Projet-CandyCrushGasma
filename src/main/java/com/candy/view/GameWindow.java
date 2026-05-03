package com.candy.view;

import com.candy.model.Grid;
import com.candy.controller.GameController;
import javax.swing.*;
import java.awt.*;

public class GameWindow extends JFrame {
    private Grid grid;
    private JButton[][] buttons;
    private GameController controller;

    public GameWindow(Grid grid) {
        this.grid = grid;
        this.buttons = new JButton[grid.getRows()][grid.getCols()];

        setTitle("Candy Crush Java - Projet de Fin d'Année");
        setSize(750, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Couleur de fond légèrement plus sombre pour faire ressortir les formes
        getContentPane().setBackground(new Color(35, 35, 45));

        // Utilisation d'un GridLayout avec un espacement constant
        setLayout(new GridLayout(grid.getRows(), grid.getCols(), 2, 2));

        renderGrid();
        setVisible(true);
    }

    public void setController(GameController controller) {
        this.controller = controller;
    }

    private void renderGrid() {
        getContentPane().removeAll();

        for (int r = 0; r < grid.getRows(); r++) {
            for (int c = 0; c < grid.getCols(); c++) {
                JButton button = new JButton();

                // Configuration pour un look "flat" et moderne
                button.setContentAreaFilled(false);
                button.setFocusPainted(false);

                // Ajout d'une bordure très fine pour délimiter les cases sans alourdir le visuel
                button.setBorder(BorderFactory.createLineBorder(new Color(255, 255, 255, 10), 1));

                button.setIcon(grid.getCandy(r, c).getIcon());
                buttons[r][c] = button;

                final int row = r;
                final int col = c;

                button.addActionListener(e -> {
                    if (controller != null) {
                        controller.onTileClick(row, col);
                    }
                });

                add(button);
            }
        }
        revalidate();
        repaint();
    }

    public void refresh() {
        for (int r = 0; r < grid.getRows(); r++) {
            for (int c = 0; c < grid.getCols(); c++) {
                // Mise à jour de l'icône (qui contient maintenant la forme spécifique)
                buttons[r][c].setIcon(grid.getCandy(r, c).getIcon());
            }
        }
        // Petit rafraîchissement visuel pour garantir que les changements de formes sont nets
        repaint();
    }
}