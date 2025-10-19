import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class TicTacFrame extends JFrame implements ActionListener {
    private TicTacToeButton[][] board = new TicTacToeButton[3][3];
    private char currentPlayer = 'X';
    private int moveCount = 0;

    public TicTacFrame() {
        setTitle("Tic Tac Toe - GUI Version");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // === This will show a Board Panel ===
        JPanel boardPanel = new JPanel();
        boardPanel.setLayout(new GridLayout(3, 3));

        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                board[r][c] = new TicTacToeButton(r, c);
                board[r][c].setFont(new Font("Arial", Font.BOLD, 60));
                board[r][c].addActionListener(this);
                boardPanel.add(board[r][c]);
            }
        }

        add(boardPanel, BorderLayout.CENTER);

        // === Should display a button that allows you to quit/exit  ===
        JButton quitButton = new JButton("Quit");
        quitButton.addActionListener(e -> System.exit(0));
        add(quitButton, BorderLayout.SOUTH);

        setSize(400, 450);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        TicTacToeButton clicked = (TicTacToeButton) e.getSource();

        if (!clicked.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Illegal move! Try another square.");
            return;
        }

        clicked.setValue(currentPlayer);
        moveCount++;

        if (checkWin(currentPlayer)) {
            JOptionPane.showMessageDialog(this, "Player " + currentPlayer + " wins!");
            askPlayAgain();
            return;
        }

        if (moveCount == 9) {
            JOptionPane.showMessageDialog(this, "It's a tie!");
            askPlayAgain();
            return;
        }

        // Switch player
        currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
    }

    private boolean checkWin(char player) {
        // Rows and columns set up for the game
        for (int i = 0; i < 3; i++) {
            if (board[i][0].getValue() == player && board[i][1].getValue() == player && board[i][2].getValue() == player)
                return true;
            if (board[0][i].getValue() == player && board[1][i].getValue() == player && board[2][i].getValue() == player)
                return true;
        }

        // Diagonals for the game as well
        if (board[0][0].getValue() == player && board[1][1].getValue() == player && board[2][2].getValue() == player)
            return true;
        if (board[0][2].getValue() == player && board[1][1].getValue() == player && board[2][0].getValue() == player)
            return true;

        return false;
    }

    private void askPlayAgain() {
        int choice = JOptionPane.showConfirmDialog(this, "Play again?", "Tic Tac Toe", JOptionPane.YES_NO_OPTION);
        if (choice == JOptionPane.YES_OPTION) {
            resetBoard();
        } else {
            System.exit(0);
        }
    }

    private void resetBoard() {
        for (int r = 0; r < 3; r++)
            for (int c = 0; c < 3; c++)
                board[r][c].reset();

        currentPlayer = 'X';
        moveCount = 0;
    }
}
