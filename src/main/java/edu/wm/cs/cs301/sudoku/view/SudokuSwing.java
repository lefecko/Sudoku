package edu.wm.cs.cs301.sudoku.view;

import edu.wm.cs.cs301.sudoku.model.SudokuPuzzle;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.Serial;

public class SudokuSwing extends JFrame {
    @Serial
    private static final long serialVersionUID = 1L;


    private SudokuPuzzle puzzle;
    private SudokuGridPanel gridPanel;

    public SudokuSwing(SudokuPuzzle puzzle) { //initializes sudoku swing, calls GUI
        this.puzzle = puzzle;
        this.gridPanel = new SudokuGridPanel(puzzle, this);
        createAndShowGUI();
        this.pack();
    }

    private void createAndShowGUI() { //creates the main frame, adds the menu bar and content pane
        this.setTitle("Sudoku Game");
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setJMenuBar(createMenuBar());
        this.setLayout(new BorderLayout());
        this.setLocationRelativeTo(null);

        Container contentPane = this.getContentPane();
        contentPane.add(gridPanel.getPanel());

    }

    private JMenuBar createMenuBar() { //creates the menu bar and adds functionality for the 3 options
        JMenuBar menuBar = new JMenuBar();

        JMenu menu = new JMenu("Menu");
        menuBar.add(menu);

        JMenuItem newGame = new JMenuItem("New Game");
        newGame.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                playAgain();
            }
        });
        menu.add(newGame);

        JMenuItem instructions = new JMenuItem("Instructions");
        instructions.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(null,"<html>"
                        + "<h1 style='font-size:18px;' >Sudoku</h1>"
                        + "<p> Goal: Fill a 9x9 grid with numbers 1-9, ensuring each number appears only once in each row, column, and 3x3 block. <br><br>"
                        + "<p> To play: Select the cell you want to change and type in the number you want to place there. Type 0 to clear the value. <br><br>"
                        + "<p> Note: All illegal moves, including replacing an original value of the puzzle, will result in nothing happening.<br><br>"
                        + "<p>That's it. Good luck!" + "</html>", "Sudoku Instructions", JOptionPane.INFORMATION_MESSAGE);
            }
        });
        menu.add(instructions);

        JMenuItem quit = new JMenuItem("Quit");
        quit.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });
        menu.add(quit);

        return menuBar;
    }

    public void repaintSudokuGridPanel(){ //repaints the panel after a move is made
        gridPanel = new SudokuGridPanel(puzzle, this);
        createAndShowGUI();
        this.pack();
    }

    public void solved(){ //displays the congrats message and asks if want to play again
        SudokuSwing.this.dispose();
        String[] options = {"Yes!", "No"};
        int choice = JOptionPane.showOptionDialog(null,
                "Congratulations! You solved the sudoku puzzle!" +
                        "\n \n Would you like to play again?",
                "Congratulations!",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null, options, options[0]);
        if (choice == JOptionPane.YES_OPTION){
            playAgain();
        } else if (choice == JOptionPane.NO_OPTION){
            System.exit(0);
        }
    }

    public void playAgain(){ //restarts the game, after a win or when selected in the menu
        SudokuSwing.this.dispose();
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                puzzle = new SudokuPuzzle();
                SudokuSwing main = new SudokuSwing(puzzle);
                main.setLocationRelativeTo(null);
                main.setVisible(true);
            }
        });
    }
}