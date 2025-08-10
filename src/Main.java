import model.Cell;
import model.GameResult;

public class Main {
    public static void main(String[] args) {
        GameEngine gameEngine= new GameEngine();
        boolean initialised= gameEngine.initialise();
        if(initialised){
            int player= 0;
            GameResult gameResult= new GameResult('-',false);
            while(!gameResult.isOver()){
                System.out.println("Player "+(player+1)+", make your move!");
                Cell cell= gameEngine.takeInput();
                char symbol= player==0? 'X':'O';
                gameEngine.move(cell,symbol);
                gameResult = gameEngine.isComplete();
                player = 1-player;
                gameEngine.printBoard();
            }
            if(gameResult.getWinner()=='-'){
                System.out.println("GAME DRAW!!!");
            }
            else{
                System.out.println("GAME FINISHED!!!");
                System.out.println("Winner is "+gameResult.getWinner());
            }

        }
    }
}