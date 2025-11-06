public class Score {
    private int score, startingScore;
    private int roomsVisited=0;
    private int puzzlesCompleted=0;
    private final int PUZZLE_SCORE = 10;
    
    public Score(int startingScore){
        this.startingScore = startingScore;
    }

    public void visitRoom(){
        roomsVisited += 1;
    }

    public int getRoomsVisited() {
        return roomsVisited;
    }

    public void solvePuzzle(){
        puzzlesCompleted += 1;
    }

    public double getScore(){
        score = startingScore - roomsVisited + puzzlesCompleted * PUZZLE_SCORE;
        return score;
    }
}
