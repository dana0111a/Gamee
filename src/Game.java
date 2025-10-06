public class Game {
    private Level levelOne;
    private Level levelTwo;
    private Level levelThree;
    private boolean bonus;

    /** Example constructor */
    public Game(Level l1, Level l2, Level l3, boolean bonus) {
        this.levelOne = l1;
        this.levelTwo = l2;
        this.levelThree = l3;
        this.bonus = bonus;
    }

    public boolean isBonus() {
        return bonus;
    }

    public void play() {
        // Normally would simulate gameplay; here we assume levels already have results.
    }

    /** (a) Returns score for most recently played game */
    public int getScore() {
        int score = 0;

        boolean l1 = levelOne.goalReached();
        boolean l2 = levelTwo.goalReached();
        boolean l3 = levelThree.goalReached();

        if (l1)
            score += levelOne.getPoints();
        if (l1 && l2)
            score += levelTwo.getPoints();
        if (l1 && l2 && l3)
            score += levelThree.getPoints();

        if (isBonus())
            score *= 3;

        return score;
    }

    /** (b) Simulates num plays and returns the highest score */
    public int playManyTimes(int num) {
        int highest = 0;
        for (int i = 0; i < num; i++) {
            play();
            int current = getScore();
            if (current > highest)
                highest = current;
        }
        return highest;
    }
}
