package l8q5;

public class GameTest {
    public static void main(String[] args){
        Game[] player = {new Game("Aina"), new Game("Ben")};
        Game winner = null;
        int round = 0;
        while (winner == null) {
            round++;
            System.out.print("Round " + round + ":");
            for (int i = 0; i < player.length && winner == null; i++) {
                Game p = player[i];
                int roll = p.move();
                System.out.print("  " + p.getName() + " rolls " + roll + " -> " + p.getPosition());
                if (p.isWin()) {
                    winner = p;
                }
            }
            System.out.println();
        }
        System.out.println(winner.getName() + " reaches " + winner.getPosition() + " and wins!");
    }
}
    
