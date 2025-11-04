import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Random;

/**
 * RockPaperScissorsFrame creates a GUI-based Rock Paper Scissors game.
 * It displays player/computer stats, game results, and implements
 * several strategies for the computer's move selection.
 *
 * @author Opeyemi Obute
 * @version Fall 2025
 */

public class RockPaperScissorsFrame extends JFrame {
    /** Text area to display game results */
    JTextArea results = new JTextArea(10, 50); // wider for readability

    /** arraylist to keep track of moves */
    ArrayList<String> moves = new ArrayList<>();

    /** placeholders */
    String computerSelection;
    String computerStrategy;



    /** text area to display computer win count */
    JTextArea computerWins = new JTextArea(5, 7);
    int computerScore;

    /** text area to display player win count */
    JTextArea playerWins = new JTextArea(5, 7);
    int playerScore;

    /** text area to display tie count */
    JTextArea ties = new JTextArea(5, 7);
    int tieScore;


    /** base setup */
    public RockPaperScissorsFrame() {

        setTitle("Rock Paper Scissors");

        setSize(700, 500);

        buttonPanel();

        statsPanel();

        resultsPanel();

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setVisible(true);
    }

    /** panel for buttons R,P,S and quit */
    public void buttonPanel() {

        JPanel buttonPanel = new JPanel();

        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 30, 5));


        JButton rock = new JButton("Rock");
        ImageIcon rockIcon = new ImageIcon(getClass().getResource("/rock.jpg"));

        rock.setIcon(rockIcon);


        rock.addActionListener(_ -> {

            SelectStrategy selectStrategy = new SelectStrategy();

            computerSelection = selectStrategy.getStrategy().getMove("R");

            computerStrategy = selectStrategy.getStrategyName();

            String resultMessage = isWinner("R", computerSelection);

            moves.add("R");

            results.append(resultMessage +" : "+computerStrategy + " \n");
        });

        JButton paper = new JButton("Paper");
        ImageIcon paperIcon = new ImageIcon(getClass().getResource("/paper.jpg"));

        paper.setIcon(paperIcon);

        paper.addActionListener(_ -> {
            SelectStrategy selectStrategy = new SelectStrategy();
            computerSelection = selectStrategy.getStrategy().getMove("P");
            computerStrategy = selectStrategy.getStrategyName();
            String resultMessage = isWinner("P", computerSelection);
            moves.add("P");

            results.append(resultMessage +" : "+computerStrategy + " \n");
        });

        JButton scissors = new JButton("Scissors");
        ImageIcon scissorsIcon = new ImageIcon(getClass().getResource("/scissors.jpg"));

        scissors.setIcon(scissorsIcon);

        scissors.addActionListener(_ -> {
            SelectStrategy selectStrategy = new SelectStrategy();
            computerSelection = selectStrategy.getStrategy().getMove("S");
            computerStrategy = selectStrategy.getStrategyName();
            String resultMessage = isWinner("S", computerSelection);
            moves.add("S");

            results.append(resultMessage +" : "+computerStrategy + " \n");
        });

        JButton quit = new JButton("Quit");
        ImageIcon quitIcon = new ImageIcon(getClass().getResource("/quit.jpg"));
        quit.setIcon(quitIcon);
        quit.addActionListener(_ -> System.exit(0));




        buttonPanel.add(rock);
        buttonPanel.add(paper);
        buttonPanel.add(scissors);
        buttonPanel.add(quit);
        buttonPanel.setBackground(Color.GRAY);
        buttonPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK));

        add(buttonPanel,BorderLayout.NORTH);

    }

    /** display stats for wins and ties */
    public void statsPanel() {
        JPanel statsPanel = new JPanel();
        statsPanel.setBackground(Color.CYAN);
        statsPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 90, 30));

        // --- Player Wins ---
        JPanel playerPanel = new JPanel(new BorderLayout());
        JLabel playerWinsLabel = new JLabel("Player Wins!", JLabel.CENTER);

        playerWins.setEditable(false);
        playerWins.setBackground(Color.GRAY);
        playerPanel.add(playerWinsLabel, BorderLayout.NORTH);
        playerPanel.add(playerWins, BorderLayout.CENTER);

        // --- Computer Wins ---
        JPanel computerPanel = new JPanel(new BorderLayout());
        JLabel computerWinsLabel = new JLabel("Computer Wins!", JLabel.CENTER);

        computerWins.setEditable(false);
        computerWins.setBackground(Color.GRAY);
        computerPanel.add(computerWinsLabel, BorderLayout.NORTH);
        computerPanel.add(computerWins, BorderLayout.CENTER);

        // --- Ties ---
        JPanel tiesPanel = new JPanel(new BorderLayout());
        JLabel tiesLabel = new JLabel("Ties!", JLabel.CENTER);

        ties.setEditable(false);
        ties.setBackground(Color.GRAY);
        tiesPanel.add(tiesLabel, BorderLayout.NORTH);
        tiesPanel.add(ties, BorderLayout.CENTER);

        // Add all mini-panels to the main statsPanel
        statsPanel.add(playerPanel);
        statsPanel.add(computerPanel);
        statsPanel.add(tiesPanel);

        add(statsPanel, BorderLayout.CENTER);
    }

    /**  RESULT MESSAGE OUTPUT */
    public void resultsPanel() {
        JPanel resultsPanel = new JPanel();
        resultsPanel.setBackground(Color.GREEN);
        resultsPanel.setLayout(new FlowLayout(FlowLayout.CENTER));

        // Create text area
        results.setFont(new Font("TimesRoman", Font.PLAIN, 18));

        results.setLineWrap(true);
        results.setWrapStyleWord(true);
        results.setEditable(false);
        results.setBackground(Color.GRAY);
        results.setColumns(40);
        results.setRows(10);



        JScrollPane scrollPane = new JScrollPane(results);

        resultsPanel.add(scrollPane);



        // Add panel to the frame
        add(resultsPanel, BorderLayout.SOUTH);
    }


    public class LeastUsedStrategy implements Strategy {

        @Override
        public String getMove(String playerMove) {
            int rockCount = 0;
            int paperCount = 0;
            int scissorsCount = 0;

            // Count occurrences
            for (String move : moves) {
                switch (move) {
                    case "R": rockCount++; break;
                    case "P": paperCount++; break;
                    case "S": scissorsCount++; break;
                }
            }

            // Determine least used move
            if (rockCount <= paperCount && rockCount <= scissorsCount) {
                return "R";
            } else if (paperCount <= rockCount && paperCount <= scissorsCount) {
                return "P";
            } else {
                return "S";
            }





        }
    }
    public class MostUsedStrategy implements Strategy {

        @Override
        public String getMove(String playerMove) {
            int rockCount = 0;
            int paperCount = 0;
            int scissorsCount = 0;

            // Count occurrences
            for (String move : moves) {
                switch (move) {
                    case "R": rockCount++; break;
                    case "P": paperCount++; break;
                    case "S": scissorsCount++; break;
                }
            }

            // Determine most used move
            if (rockCount >= paperCount && rockCount >= scissorsCount) {
                return "R";
            } else if (paperCount >= rockCount && paperCount >= scissorsCount) {
                return "P";
            } else {
                return "S";
            }
        }
    }

    public class LastUsedStrategy implements Strategy {
        @Override
        public String getMove(String playerMove) {

//            return last player move

            return moves.getLast();


        }
    }
    public class SelectStrategy {

        private Strategy strategy; // The chosen strategy
        private String strategyName;

        public SelectStrategy() {
            Random random = new Random();

            // Generate a single random value from 1 to 100 inclusive
            int probability = random.nextInt(100) + 1;

            // Select strategy based on the probability ranges
            if (probability >= 1 && probability <= 10) {
                strategy = new CheatStrategy();       // 1-10
                strategyName = "CheatStrategy";
            } else if (probability >= 11 && probability <= 30) {
                strategy = new LeastUsedStrategy();   // 11-30
                strategyName = "LeastUsedStrategy";
            } else if (probability >= 31 && probability <= 50) {
                strategy = new MostUsedStrategy();    // 31-50
                strategyName = "MostUsedStrategy";
            } else if (probability >= 51 && probability <= 70) {
                if (moves.isEmpty()) {
                    strategy = new RandomStrategy();
                    strategyName = "RandomStrategy";
                }else {
                    strategy = new LastUsedStrategy();
                    strategyName = "LastUsedStrategy";
                }                   // 51-70
            } else if (probability >= 71 && probability <= 100) {
                strategy = new RandomStrategy();      // 71-100
                strategyName = "RandomStrategy";
            }
        }


        /**
         * Returns the selected strategy.
         */
        public Strategy getStrategy() {
            return strategy;
        }
        public String getStrategyName() {
            return strategyName;
        }
    }

    public String isWinner(String playerMove, String computerMove) {
        // Tie case
        if (playerMove.equals(computerMove)) {
            tieScore ++;

            ties.setText(String.valueOf(tieScore));
            return "It's a tie!";

        }

        // Player wins cases
        if (playerMove.equals("R") && computerMove.equals("S")) {
            playerScore ++;
            playerWins.setText(String.valueOf(playerScore));
            return "Player wins! Rock beats Scissors";
        }
        if (playerMove.equals("P") && computerMove.equals("R")) {
            playerScore ++;
            playerWins.setText(String.valueOf(playerScore));
            return "Player wins! Paper beats Rock";
        }
        if (playerMove.equals("S") && computerMove.equals("P")) {
            playerScore ++;
            playerWins.setText(String.valueOf(playerScore));
            return "Player wins! Scissors beats Paper";
        }

        // Computer wins (all remaining cases)
        if (computerMove.equals("R") && playerMove.equals("S")) {
            computerScore ++;
            computerWins.setText(String.valueOf(computerScore));
            return "Computer wins! Rock beats Scissors";
        }
        if (computerMove.equals("P") && playerMove.equals("R")) {
            computerScore ++;
            computerWins.setText(String.valueOf(computerScore));
            return "Computer wins! Paper beats Rock";
        }
        if (computerMove.equals("S") && playerMove.equals("P")) {
            computerScore ++;
            computerWins.setText(String.valueOf(computerScore));
            return "Computer wins! Scissors beats Paper";
        }

        // Fallback
        return "Invalid input!";
    }







}