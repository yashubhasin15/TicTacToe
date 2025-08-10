package model;

public class TicTacToeBoard implements Board{
    private final char [][] board;
    private static final int ROWS = 3;
    private static final int COLS = 3;

    public TicTacToeBoard(){
        board= new char[3][3];
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                board[i][j]= '-';
            }
        }
    }
    @Override
    public char getCell(Cell cell){
        return board[cell.getRow()][cell.getCol()];
    }

    @Override
    public void setCell(Cell cell, char symbol){
        board[cell.getRow()][cell.getCol()]= symbol;
    }

    @Override
    public void display(){
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                System.out.print(board[i][j]);
            }
            System.out.println();
        }
    }

    @Override
    public int getRows() {
        return ROWS;
    }

    @Override
    public int getCols() {
        return COLS;
    }
}
