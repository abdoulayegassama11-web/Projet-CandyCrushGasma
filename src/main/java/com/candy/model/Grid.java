package com.candy.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Grid {
    private int rows, cols;
    private Candy[][] matrix;

    public Grid(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        this.matrix = new Candy[rows][cols];
        fillGrid();
    }

    public void fillGrid() {
        Random rand = new Random();
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                matrix[r][c] = new Candy(rand.nextInt(5));
            }
        }
        // Nettoyage initial pour ne pas commencer avec des matches gratuits
        processMatches();
    }

    public void swap(int r1, int c1, int r2, int c2) {
        Candy temp = matrix[r1][c1];
        matrix[r1][c1] = matrix[r2][c2];
        matrix[r2][c2] = temp;
    }

    public List<int[]> findMatches() {
        List<int[]> matches = new ArrayList<>();

        // Vérification horizontale
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols - 2; c++) {
                int type = matrix[r][c].getType();
                if (type == matrix[r][c + 1].getType() && type == matrix[r][c + 2].getType()) {
                    matches.add(new int[]{r, c});
                    matches.add(new int[]{r, c + 1});
                    matches.add(new int[]{r, c + 2});
                }
            }
        }

        // Vérification verticale
        for (int c = 0; c < cols; c++) {
            for (int r = 0; r < rows - 2; r++) {
                int type = matrix[r][c].getType();
                if (type == matrix[r + 1][c].getType() && type == matrix[r + 2][c].getType()) {
                    matches.add(new int[]{r, c});
                    matches.add(new int[]{r + 1, c});
                    matches.add(new int[]{r + 2, c});
                }
            }
        }
        return matches;
    }

    /**
     * Gère la suppression, la chute et les combos en chaîne.
     */
    public void processMatches() {
        List<int[]> matches = findMatches();
        Random rand = new Random();

        // Tant qu'il y a des alignements (gestion des réactions en chaîne)
        while (!matches.isEmpty()) {

            // 1. Supprimer les bonbons (mise à null temporaire)
            for (int[] pos : matches) {
                matrix[pos[0]][pos[1]] = null;
            }

            // 2. Faire descendre les bonbons pour chaque colonne
            for (int c = 0; c < cols; c++) {
                int emptyRow = rows - 1; // On commence par le bas

                for (int r = rows - 1; r >= 0; r--) {
                    if (matrix[r][c] != null) {
                        // Si la case n'est pas vide, on fait descendre le bonbon
                        Candy temp = matrix[r][c];
                        matrix[r][c] = null;
                        matrix[emptyRow][c] = temp;
                        emptyRow--;
                    }
                }

                // 3. Remplir le haut de la colonne avec de nouveaux bonbons
                for (int r = emptyRow; r >= 0; r--) {
                    matrix[r][c] = new Candy(rand.nextInt(5));
                }
            }

            // 4. On cherche s'il y a de nouveaux matches après la chute
            matches = findMatches();
        }
    }

    public Candy getCandy(int r, int c) { return matrix[r][c]; }
    public int getRows() { return rows; }
    public int getCols() { return cols; }
}