package model;

public enum Game {
    TIC_TAC_TOE("tictactoe");

    private final String name;
    Game(String name) {
        this.name= name;
    }

    static public Game fromName(String name){
        for(Game game: Game.values()){
            if(game.name.equalsIgnoreCase(name)) return game;
        }
        throw new IllegalArgumentException("No matching game found");
    }


}
