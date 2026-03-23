import java.util.*;

class Game {
    Board board;
    Queue<Player> players;
    Dice dice;
    int maxCell;

    public Game(int n, int numPlayers) {
        board = new Board(n);
        dice = new Dice();
        players = new LinkedList<>();

        for (int i = 1; i <= numPlayers; i++) {
            players.add(new Player("P" + i));
        }

        maxCell = n * n;
    }

    public void startGame() {
        while (players.size() > 1) {
            Player current = players.poll();

            int roll = dice.roll();
            System.out.println(current.name + " rolled " + roll);

            if (current.position + roll <= maxCell) {
                current.move(roll);
                current.position = board.getNextPosition(current.position);
            }

            System.out.println(current.name + " at " + current.position);

            if (current.position == maxCell) {
                System.out.println(current.name + " wins!");
            } else {
                players.add(current);
            }
        }
    }
}