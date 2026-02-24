import java.util.Random;

public class RandomStrategy implements Strategy {
    private final Random rnd = new Random();
    private final String[] moves = {"R", "P", "S"};

    @Override
    public String getMove(String playerMove) {
        return moves[rnd.nextInt(3)];
    }
}