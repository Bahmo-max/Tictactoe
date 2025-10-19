import javax.swing.*;



public class TicTacToeButton extends JButton {
    private int row;
    private int col;
    private char value = ' '; // Could be X, Blank or 'O'

    public TicTacToeButton(int row, int col) {
        this.row = row;
        this.col = col;
    }

    public int getRow() { return row; }
    public int getCol() { return col; }

    public char getValue() { return value; }
    public void setValue(char v) {
        value = v;
        setText(String.valueOf(v)); // This will show me the symbol
    }

    public boolean isEmpty() {
        return value == ' ';
    }

    public void reset() {
        value = ' ';
        setText("");
    }
}
