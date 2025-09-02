package edu.wm.cs.cs301.sudoku.view;

import edu.wm.cs.cs301.sudoku.model.SudokuPuzzle;

import javax.swing.*;
import java.awt.event.ActionEvent;

public class SudokuKeyMappings {

    private final JButton button;
    private final SudokuPuzzle puzzle;
    private final SudokuSwing model;
    private final int row;
    private final int col;

    public SudokuKeyMappings(JButton button, int cell, SudokuPuzzle puzzle, SudokuSwing model){ //initializes the class, provides reference to button, puzzle, model, and cell
        this.button = button;
        this.puzzle = puzzle;
        this.model = model;
        this.row = cell/9;
        this.col = cell%9;
    }

    public JButton addKeyMapping(){ //adds the key mapping to buttons
        InputMap inputMap = button.getInputMap(JComponent.WHEN_FOCUSED);
        ActionMap actionMap = button.getActionMap();

        for (int k = 0; k <= 9; k++) {
            int number = k;

            String key = String.valueOf(k);
            KeyStroke ks = KeyStroke.getKeyStroke(key);
            String actionKey = "pressed_" + key;

            inputMap.put(ks, actionKey);
            actionMap.put(actionKey, new AbstractAction() {
                @Override
                public void actionPerformed(ActionEvent e) { //updates the board with a move if valid, no update if invalid, calls solved if grid complete
                    int indicator = puzzle.updateBoard(row, col, number);

                    if (indicator == 1){
                        if (number == 0){
                            button.setText(" ");
                        }
                        else {
                            button.setText(key);
                        }
                        model.repaintSudokuGridPanel();
                    }
                    if (indicator == 2){
                        button.setText(key);
                        model.solved();
                    }
                }
            });
        }
        return button;
    }
}
