import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.util.Random;

public class RockPaperScissorsFrame extends JFrame {
    JButton rockBtn, paperBtn, scissBtn, quitBtn;
    JTextArea resultsArea;
    JTextField pWinField, cWinField, tieField;

    int pWins = 0, cWins = 0, ties = 0;
    int pRock = 0, pPaper = 0, pSciss = 0;
    String lastMove = null;
    Random rnd = new Random();

    public RockPaperScissorsFrame() {
        setTitle("Rock Paper Scissors Game");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        createNorthPanel();
        createCenterPanel();
        createSouthPanel();

        setSize(600, 600);
        setLocationRelativeTo(null);
    }

    private void createNorthPanel() {
        JPanel northPnl = new JPanel();
        JLabel title = new JLabel("Rock Paper Scissors Game");
        title.setFont(new Font("Serif", Font.BOLD, 32));
        northPnl.add(title);
        add(northPnl, BorderLayout.NORTH);
    }

    private void createCenterPanel() {
        JPanel centerPnl = new JPanel(new GridLayout(1, 4));
        centerPnl.setBorder(new TitledBorder("Choose Your Move"));

        rockBtn = new JButton(new ImageIcon("src/rock.png"));
        paperBtn = new JButton(new ImageIcon("src/paper.png"));
        scissBtn = new JButton(new ImageIcon("src/scissors.png"));
        quitBtn = new JButton(new ImageIcon("src/quit.png"));

        rockBtn.addActionListener(e -> playGame("R"));
        paperBtn.addActionListener(e -> playGame("P"));
        scissBtn.addActionListener(e -> playGame("S"));
        quitBtn.addActionListener(e -> System.exit(0));

        centerPnl.add(rockBtn); centerPnl.add(paperBtn);
        centerPnl.add(scissBtn); centerPnl.add(quitBtn);
        add(centerPnl, BorderLayout.CENTER);
    }

    private void createSouthPanel() {
        JPanel southPnl = new JPanel(new BorderLayout());

        JPanel statPnl = new JPanel();
        pWinField = new JTextField("0", 5); pWinField.setEditable(false);
        cWinField = new JTextField("0", 5); cWinField.setEditable(false);
        tieField = new JTextField("0", 5); tieField.setEditable(false);

        statPnl.add(new JLabel("Player Wins:")); statPnl.add(pWinField);
        statPnl.add(new JLabel("Computer Wins:")); statPnl.add(cWinField);
        statPnl.add(new JLabel("Ties:")); statPnl.add(tieField);

        resultsArea = new JTextArea(10, 40);
        JScrollPane pane = new JScrollPane(resultsArea);

        southPnl.add(statPnl, BorderLayout.NORTH);
        southPnl.add(pane, BorderLayout.CENTER);
        add(southPnl, BorderLayout.SOUTH);
    }

    private void playGame(String playerMove) {
        Strategy strategy;
        String stratName;
        int roll = rnd.nextInt(100) + 1;

        if (roll <= 10) { strategy = new CheatStrategy(); stratName = "Cheat"; }
        else if (roll <= 30) { strategy = new LeastUsedStrategy(); stratName = "Least Used"; }
        else if (roll <= 50) { strategy = new MostUsedStrategy(); stratName = "Most Used"; }
        else if (roll <= 70) { strategy = new LastUsedStrategy(); stratName = "Last Used"; }
        else { strategy = new RandomStrategy(); stratName = "Random"; }

        String compMove = strategy.getMove(playerMove);
        processResult(playerMove, compMove, stratName);

        if (playerMove.equals("R")) pRock++;
        else if (playerMove.equals("P")) pPaper++;
        else pSciss++;
        lastMove = playerMove;
    }

    private void processResult(String p, String c, String sName) {
        String outcome;
        if (p.equals(c)) { outcome = "Tie"; ties++; }
        else if ((p.equals("R") && c.equals("S")) || (p.equals("P") && c.equals("R")) || (p.equals("S") && c.equals("P"))) {
            outcome = "Player wins"; pWins++;
        } else {
            outcome = "Computer wins"; cWins++;
        }

        resultsArea.append(outcome + " (Computer used: " + sName + ")\n");
        pWinField.setText(""+pWins); cWinField.setText(""+cWins); tieField.setText(""+ties);
    }

    private class LeastUsedStrategy implements Strategy {
        public String getMove(String p) {
            if (pRock <= pPaper && pRock <= pSciss) return "P";
            if (pPaper <= pRock && pPaper <= pSciss) return "S";
            return "R";
        }
    }
    private class MostUsedStrategy implements Strategy {
        public String getMove(String p) {
            if (pRock >= pPaper && pRock >= pSciss) return "P";
            if (pPaper >= pRock && pPaper >= pSciss) return "S";
            return "R";
        }
    }
    private class LastUsedStrategy implements Strategy {
        public String getMove(String p) { return (lastMove == null) ? "R" : lastMove; }
    }
}