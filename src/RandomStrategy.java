import java.util.Random;
public class RandomStrategy implements Strategy {

    @Override
    public String getMove(String playerMove) {
        Random random = new Random();

        // Define the three numbers you want to choose from
        int[] numbers = {1, 2, 3};

        // Pick a random index from 0 to 2
        int index = random.nextInt(numbers.length);

        // Get the chosen number
        int chosenNumber = numbers[index];

        switch (chosenNumber) {
            case 1:
                return "R"; // Rock
            case 2:
                return "P"; // Paper
            case 3:
                return "S"; // Scissors
            default:
                return "R"; // fallback (should never happen)
        }
    }
}