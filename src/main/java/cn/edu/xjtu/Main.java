package cn.edu.xjtu;

public class Main {
    public static void main(String[] args) {
        Game newGame = new Game();
        javax.swing.SwingUtilities.invokeLater(() -> new GameFrame(newGame));
    }
}