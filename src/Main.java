public class Main {
    public static void main(String[] args) {
        Level l1 = new Level(true, 50);
        Level l2 = new Level(true, 100);
        Level l3 = new Level(false, 150);

        Game g = new Game(l1, l2, l3, true); // bonus game
        g.play();
        System.out.println("Score: " + g.getScore());
        System.out.println("Highest from 5 plays: " + g.playManyTimes(5));
    }
}
