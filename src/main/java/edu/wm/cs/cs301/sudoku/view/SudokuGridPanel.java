package edu.wm.cs.cs301.sudoku.view;

import edu.wm.cs.cs301.sudoku.model.SudokuPuzzle;

import javax.swing.*;
import java.awt.*;

public class SudokuGridPanel {

    private final SudokuPuzzle puzzle;
    private final SudokuSwing model;
    private final JPanel mainPanel;

    public SudokuGridPanel(SudokuPuzzle puzzle, SudokuSwing model){ //initializes the grid panel
        this.puzzle = puzzle;
        this.model = model;
        this.mainPanel = new JPanel();
        drawGrid();
    }

    private void drawGrid() { //draws the grid and buttons within the grid, calls the sudoku key mappings
        int NUM_ROWS = 3;
        int NUM_COLS = 3;


         mainPanel.setLayout(new GridLayout(NUM_ROWS, NUM_COLS));

        int mainCounter = 0;
        int skipCounter = 0;

        for (int row = 0; row < NUM_ROWS; row++) {
            for (int col = 0; col < NUM_COLS; col++) {
                JPanel panel = new JPanel();
                panel.setLayout(new GridLayout(NUM_ROWS, NUM_COLS));
                panel.setBorder(BorderFactory.createLineBorder(Color.BLACK));
                mainPanel.add(panel);

                for (int j = 1; j <= NUM_ROWS * NUM_COLS; j++) {
                    JPanel panelA = new JPanel();
                    panelA.setBorder(BorderFactory.createLineBorder(Color.GRAY));
                    panelA.setBackground(Color.white);
                    int value = puzzle.getCell(mainCounter);
                    JButton button = new JButton(String.valueOf(value));
                    if (value == 0){
                        button.setText(" ");
                    }
                    button.setPreferredSize(new Dimension(40, 40));

                    SudokuKeyMappings keyMap = new SudokuKeyMappings(button, mainCounter, puzzle, model);
                    button = keyMap.addKeyMapping();

                    mainCounter++;
                    skipCounter++;
                    if (skipCounter == 3 || skipCounter == 6 || skipCounter == 12 || skipCounter == 15 || skipCounter == 21 || skipCounter == 24) {
                        mainCounter = mainCounter + 6;
                    }
                    if (skipCounter == 9 || skipCounter == 18) {
                        mainCounter = mainCounter - 18;
                    }
                    if (skipCounter == 27) {
                        skipCounter = 0;
                    }

                    panelA.add(button);
                    panel.add(panelA);
                }
            }
        }
    }

    public JPanel getPanel(){ //returns the panel for sudoku swing
        return mainPanel;
    }
}
