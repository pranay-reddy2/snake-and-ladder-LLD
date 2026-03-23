class Player {
    String name;
    int position;

    public Player(String name) {
        this.name = name;
        this.position = 0;
    }

    public void move(int steps) {
        this.position += steps;
    }
}