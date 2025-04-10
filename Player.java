import java.util.List;
import java.util.ArrayList;

public class Player {

    PaishoInterface paisho;
    String name;
    String ID; // ID-Nr as String as it won't be changed just read
    int score; //number of times won harmonies
    int setGoalHarmony;
    int remStones; //starts at 28(?)
    boolean yourTurn; //indicates if certain player is allowed to make move
    //method mit Steinstapel(); -> placeNewStone(); wenn noch kein Stein auf Brett oder neuer STein gelegt werden soll
    //moveExistingStone();, wenn Stein auf GameBoard bewegt werden soll
    //method validMove(); checks Gamestate if Stone in/out boundry
    //method scoredHarmony(); checks gamestate for poss. points
    //method checkWon();
    //method resultGame();

}
