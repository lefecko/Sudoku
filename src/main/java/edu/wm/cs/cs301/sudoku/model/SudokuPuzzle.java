package edu.wm.cs.cs301.sudoku.model;

import javax.swing.*;
import java.util.*;

public class SudokuPuzzle {
    public static final int NUM_ROWS = 9;
    public static final int NUM_COLS = 9;

    public static final int EMPTY = 0;

    // the current version of the puzzle including valid player moves
    private final int[][] current = new int[NUM_ROWS][NUM_COLS];

    // the solution to the current puzzle
    private final int[][] solution = new int[NUM_ROWS][NUM_COLS];

    private final int[][] unsolved = new int[NUM_ROWS][NUM_COLS];

    int counter;

    public SudokuPuzzle() { //initializes the puzzle, creating the current, solution, and unsolved grids
        fillGrid(solution);
        for (int i = 0; i < 9; i++){
            for (int j = 0; j<9; j++){
                unsolved[i][j] = solution[i][j];
            }
        }
        int attempts = 5;
        counter = 1;
        Random random = new Random();
        while (attempts > 0){
            int row = random.nextInt(9);
            int col = random.nextInt(9);
            while (unsolved[row][col] == 0){
                row = random.nextInt(9);
                col = random.nextInt(9);
            }
            int backup = unsolved[row][col];
            unsolved[row][col] = 0;
            int[][] copyGrid = new int[9][9];
            for (int i = 0; i < 9; i++) {
                for (int j = 0; j < 9; j++) {
                    copyGrid[i][j] = unsolved[i][j];
                }
            }
            counter = 0;
            solveGrid(copyGrid);
            if (counter != 1){
                unsolved[row][col] = backup;
                attempts -= 1;
            }
        }
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                current[i][j] = unsolved[i][j];
            }
        }
    }

    public int[][] getCurrent() { //returns the current grid
        return current;
    }

    public int[][] getSolution() { //returns the solution
        return solution;
    }

    private boolean solveGrid(int[][] grid){ //sees how many possible solutions there are to the puzzle
        for (int i = 0; i < 81; i++){
            int row = i/9;
            int col = i%9;
            if (grid[row][col] == 0){
                for (int j = 1; j<10; j++){
                    if (isValidPlacement(grid, row, col, j)){
                        grid[row][col] = j;
                        if (checkGrid(grid)){
                            counter++;
                            if (counter > 1){
                                return false;
                            }
                        }
                        else{
                            if (solveGrid(grid)){
                                return true;
                            }
                        }
                        grid[row][col] = 0;
                    }
                }
                return false;
            }
        }
        return true;
    }

    private boolean fillGrid(int[][] grid) { //fills the grid randomly to make the solution grid
        List<Integer> list = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9);
        ArrayList<Integer> numberList = new ArrayList<>(list);
        for (int i = 0; i < 81; i++) {
            int row = i / 9;
            int col = i % 9;
            if (grid[row][col] == 0) {
                Collections.shuffle(numberList);
                for (int next : numberList) {
                    if (isValidPlacement(grid, row, col, next)) {
                        grid[row][col] = next;

                        if (checkGrid(grid)) {
                            return true;
                        }
                        if (fillGrid(grid)) {
                            return true;
                        }

                        grid[row][col] = 0;
                    }
                }
                return false;
            }
        }
        return true;
    }

    private boolean checkGrid(int[][] grid) { //checks to see if the grid is full
        for (int i = 0; i < 9; i++)
            for (int j = 0; j < 9; j++) {
                if (grid[i][j] == 0) {
                    return false;
                }
            }
        return true;
    }

    private boolean isValidPlacement(int[][] grid, int row, int col, int number) { //checks to see if a move is valid
        for (int i = 0; i<9; i++) {
            if (grid[row][i] == number) {
                return false;
            }
            if (grid[i][col] == number) {
                return false;
            }
        }
        int square = checkSubsquare(grid, row, col, number);
        if (square == 0) {
            return false;
        }

        return true;
    }

    public int updateBoard(int r, int c, int number){ //if a move is invalid, return 0, if valid update board and return 1, if solved, solve and return 2
        if (unsolved[r][c] != 0){
            return 0;
        }
        if (number == 0 && current[r][c] == 0){
            return 0;
        }
        if (number == 0){
            current[r][c] = number;
            return 1;
        }
        for (int i = 0; i<9; i++){
            if (current[r][i] == number){
                return 0;
            }
            if (current[i][c] == number){
                return 0;
            }
        }
        int test = checkSubsquare(current, r, c, number);
        if (test == 0){
            return 0;
        }
        current[r][c] = number;
        if(Arrays.deepEquals(current, solution)){
            return 2;
        }
        //prettyPrint(current);
        return 1;
    }

    public int checkSubsquare(int[][] grid, int r, int c, int number){ //checks to see if number is already in the subsquare
        if (r == 0 || r == 1 || r ==2){
            if (c == 0 || c == 1 || c ==2){
                for (int i = 0; i<3; i++){
                    for (int j = 0; j<3; j++){
                        if (grid[i][j] == number) {
                            return 0;
                        }
                    }
                }
            }
        }
        if (r == 0 || r == 1 || r ==2){
            if (c == 3 || c == 4 || c ==5){
                for (int i = 0; i<3; i++){
                    for (int j = 3; j<6; j++){
                        if (grid[i][j] == number) {
                            return 0;
                        }
                    }
                }
            }
        }
        if (r == 0 || r == 1 || r ==2){
            if (c == 6 || c == 7 || c ==8){
                for (int i = 0; i<3; i++){
                    for (int j = 6; j<9; j++){
                        if (grid[i][j] == number) {
                            return 0;
                        }
                    }
                }
            }
        }
        if (r == 3 || r == 4 || r ==5){
            if (c == 0 || c == 1 || c ==2){
                for (int i = 3; i<6; i++){
                    for (int j = 0; j<3; j++){
                        if (grid[i][j] == number) {
                            return 0;
                        }
                    }
                }
            }
        }
        if (r == 3 || r == 4 || r ==5){
            if (c == 3 || c == 4 || c ==5){
                for (int i = 3; i<6; i++){
                    for (int j = 3; j<6; j++){
                        if (grid[i][j] == number) {
                            return 0;
                        }
                    }
                }
            }
        }
        if (r == 3 || r == 4 || r ==5){
            if (c == 6 || c == 7 || c ==8){
                for (int i = 3; i<6; i++){
                    for (int j = 6; j<9; j++){
                        if (grid[i][j] == number) {
                            return 0;
                        }
                    }
                }
            }
        }
        if (r == 6 || r == 7 || r ==8){
            if (c == 0 || c == 1 || c ==2){
                for (int i = 6; i<9; i++){
                    for (int j = 0; j<3; j++){
                        if (grid[i][j] == number) {
                            return 0;
                        }
                    }
                }
            }
        }
        if (r == 6 || r == 7 || r ==8){
            if (c == 3 || c == 4 || c ==5){
                for (int i = 6; i<9; i++){
                    for (int j = 3; j<6; j++){
                        if (grid[i][j] == number) {
                            return 0;
                        }
                    }
                }
            }
        }
        if (r == 6 || r == 7 || r ==8){
            if (c == 6 || c == 7 || c ==8){
                for (int i = 6; i<9; i++){
                    for (int j = 6; j<9; j++){
                        if (grid[i][j] == number) {
                            return 0;
                        }
                    }
                }
            }
        }
        return 1;
    }

    public int getCell(int count){ //returns the right cell from a count 0-80
        int row = count/9;
        int col  = count%9;
        return current[row][col];
    }
}
