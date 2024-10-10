package model;

public class Score {

    private int score;
    private int startingScore;

    public Score(){
        this.score = 0;
    }


    // REQUIRES: x > 0
    // MODIFIES: this
    // EFFECTS: increase the score by x
    public int increaseScore(int x){
        this.score += x;
        return score;
    }

    public int getScore(){
        return score;
    }
}
