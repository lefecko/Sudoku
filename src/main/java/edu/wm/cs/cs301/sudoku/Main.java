package edu.wm.cs.cs301.sudoku;
import edu.wm.cs.cs301.sudoku.model.SudokuPuzzle;
import edu.wm.cs.cs301.sudoku.view.SudokuSwing;

import javax.swing.*;
import java.util.Objects;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) { //creates the puzzle, runs the GUI interface, displays the opening message
        SudokuPuzzle puzzle = new SudokuPuzzle();
        javax.swing.SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                SudokuSwing main = new SudokuSwing(puzzle);
                main.setLocationRelativeTo(null);
                main.setVisible(true);
                JOptionPane.showMessageDialog(main, "<html>"
                        +"<h1 style='font-size:18px;' >Sudoku</h1>"
                        + "<p> Goal: Fill a 9x9 grid with numbers 1-9, ensuring each number appears only once in each row, column, and 3x3 block. <br><br>"
                        + "<p> To play: Select the cell you want to change and type in the number you want to place there. Type 0 to clear the value. <br><br>"
                        + "<p> Note: All illegal moves, including replacing an original value of the puzzle, will result in nothing happening.<br><br>"
                        + "<p>That's it. Good luck!" + "</html>", "Sudoku Instructions", JOptionPane.INFORMATION_MESSAGE);
            }
        });
    }
}