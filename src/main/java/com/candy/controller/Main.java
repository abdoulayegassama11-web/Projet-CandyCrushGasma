package com.candy.controller;

import com.candy.model.Grid;
import com.candy.view.GameWindow;

public class Main {
    public static void main(String[] args) {
        Grid grid = new Grid(8, 8);
        GameWindow view = new GameWindow(grid);

        // On crée le contrôleur et on le connecte à la vue
        GameController controller = new GameController(grid, view);
        view.setController(controller);
    }
}