import model.*;

import java.util.Scanner;

public class GameEngine {
    private Board board;
    private final Scanner sc;

    public GameEngine() {
        sc= new Scanner(System.in);
    }

    public boolean initialise(){
        System.out.println("Please enter the game you want to play. Press Q to quit.");
        String gameName= sc.nextLine();
        if("Q".equalsIgnoreCase(gameName)) return false;
        try{
            Game game= Game.fromName(gameName);
            if(Game.TIC_TAC_TOE.equals(game)){
                board= new TicTacToeBoard();
            }
            return true;
        }
        catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
            return initialise();
        }
    }

    public void printBoard(){
        board.display();
    }

    public void move(Cell cell, char symbol){
        board.setCell(cell,symbol);
    }

    public Cell takeInput(){
        System.out.println("Enter your row and column");
        Cell cell= new Cell(sc.nextInt(), sc.nextInt());

        if(!checkValid(cell)){
            System.out.println("Invalid row and column");
            return takeInput();
        }
        return cell;
    }

    private boolean checkValid(Cell cell) {
        int rows= board.getRows();
        int cols= board.getCols();
        return cell.getRow() >= 0 &&
                cell.getRow() < rows &&
                cell.getCol() >= 0 &&
                cell.getCol() < cols &&
                board.getCell(cell) == '-';
    }

    public GameResult isComplete(){
        int rows= board.getRows();
        int cols= board.getCols();

        //check rows
        for(int i=0;i<rows;i++){
            char firstCharacter= board.getCell(new Cell(i,0));
            if(firstCharacter=='-') continue;
            boolean allSame= true;
            for(int j=1;j<cols;j++){
                if(firstCharacter!=board.getCell(new Cell(i,j))){
                    allSame= false;
                    break;
                }
            }
            if(allSame) return new GameResult(firstCharacter,true);
        }

        //check cols
        for(int j=0;j<cols;j++){
            char firstCharacter= board.getCell(new Cell(0,j));
            if(firstCharacter=='-') continue;
            boolean allSame= true;
            for(int i=1;i<rows;i++){
                if(firstCharacter!=board.getCell(new Cell(i,j))){
                    allSame= false;
                    break;
                }
            }
            if(allSame) return new GameResult(firstCharacter,true);
        }


        //check diagonals
        char leftFirstCell= board.getCell(new Cell(0,0));
        if(leftFirstCell!='-'){
            boolean allSame= true;
            for(int i=1;i<Math.min(rows,cols);i++){
                if(leftFirstCell!=board.getCell(new Cell(i,i))){
                    allSame= false;
                    break;
                }
            }
            if(allSame) return new GameResult(leftFirstCell,true);
        }
        char rightFirstCell= board.getCell(new Cell(0,cols-1));
        if(rightFirstCell!='-'){
            boolean allSame= true;
            for(int i=1;i<Math.min(rows,cols);i++){
                if(rightFirstCell!=board.getCell(new Cell(i,cols-i-1))){
                    allSame= false;
                    break;
                }
            }
            if(allSame) return new GameResult(rightFirstCell,true);
        }


        //check board filled
        boolean boardFilled= true;
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                if(board.getCell(new Cell(i,j))=='-'){
                    boardFilled= false;
                    break;
                }
                if(!boardFilled) break;
            }
        }

        return new GameResult('-',boardFilled);
    }

}
