package com.candy.controller;

import com.candy.model.Grid;
import com.candy.view.GameWindow;

public class GameController {
    private Grid grid;
    private GameWindow view;
    private int firstRow = -1;
    private int firstCol = -1;

    public GameController(Grid grid, GameWindow view) {
        this.grid = grid;
        this.view = view;
    }

    public void onTileClick(int r, int c) {
        if (firstRow == -1) {
            firstRow = r;
            firstCol = c;
            System.out.println("Sélection : " + r + ", " + c);
        } else {
            if (isAdjacent(r, c, firstRow, firstCol)) {
                // 1. On tente l'échange
                grid.swap(r, c, firstRow, firstCol);

                // 2. On vérifie s'il y a un match
                if (grid.findMatches().isEmpty()) {
                    // Pas de match ? On annule l'échange (on re-swap)
                    grid.swap(r, c, firstRow, firstCol);
                    System.out.println("Aucun match, échange annulé.");
                } else {
                    // Il y a un match ! On traite et on rafraîchit
                    grid.processMatches();
                    System.out.println("Match trouvé !");
                }

                view.refresh();
            }

            firstRow = -1;
            firstCol = -1;
        }
    }

    private boolean isAdjacent(int r1, int c1, int r2, int c2) {
        return (Math.abs(r1 - r2) + Math.abs(c1 - c2)) == 1;
    }
}