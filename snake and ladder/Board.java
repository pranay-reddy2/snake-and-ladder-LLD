import java.util.*;

class Board {
    int size;
    Map<Integer, Integer> snakes = new HashMap<>();
    Map<Integer, Integer> ladders = new HashMap<>();
    int maxCell;

    public Board(int size) {
        this.size = size;
        this.maxCell = size * size;
        initBoard();
    }

    private void initBoard() {
        Random rand = new Random();

        int count = size;

        while (snakes.size() < count) {
            int head = rand.nextInt(maxCell - 1) + 2;
            int tail = rand.nextInt(head - 1) + 1;

            if (!snakes.containsKey(head) && !ladders.containsKey(head)) {
                snakes.put(head, tail);
            }
        }

        while (ladders.size() < count) {
            int start = rand.nextInt(maxCell - 1) + 1;
            int end = rand.nextInt(maxCell - start) + start + 1;

            if (!snakes.containsKey(start) && !ladders.containsKey(start)) {
                ladders.put(start, end);
            }
        }
    }

    public int getNextPosition(int pos) {
        if (snakes.containsKey(pos)) {
            System.out.println("Bitten by snake! Down to " + snakes.get(pos));
            return snakes.get(pos);
        }
        if (ladders.containsKey(pos)) {
            System.out.println("Climbed ladder! Up to " + ladders.get(pos));
            return ladders.get(pos);
        }
        return pos;
    }
}