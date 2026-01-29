import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TicTacToeGUI{

    // Игровое поле (3x3)
    private static final int SIZE = 3;
    private static JButton[][] buttons = new JButton[SIZE][SIZE];
    private static char currentPlayer = 'X';  // Начальный игрок
    private static char[][] board = new char[SIZE][SIZE];

    public static void main(String[] args) {
        // Создание основного окна
        JFrame frame = new JFrame("Крестики-Нолики");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(300, 300);

        // Создание панели для кнопок (игровое поле)
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(SIZE, SIZE));  // Сетка 3x3

        // Заполнение массива кнопок и создание действия для каждой
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                buttons[row][col] = new JButton(" ");
                buttons[row][col].setFont(new Font("Arial", Font.PLAIN, 60));
                buttons[row][col].setFocusPainted(false);  // Убираем фокус с кнопки
                buttons[row][col].setEnabled(true);  // Делаем кнопки активными
                buttons[row][col].addActionListener(new ButtonClickListener(row, col));
                panel.add(buttons[row][col]);
                board[row][col] = ' ';  // Инициализация игрового поля пустыми значениями
            }
        }

        // Добавление панели на окно
        frame.add(panel);
        frame.setVisible(true);
    }

    // Класс для обработки кликов по кнопкам
    static class ButtonClickListener implements ActionListener {
        private int row, col;

        public ButtonClickListener(int row, int col) {
            this.row = row;
            this.col = col;
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            if (board[row][col] == ' ') {  // Если ячейка пустая
                board[row][col] = currentPlayer;
                buttons[row][col].setText(String.valueOf(currentPlayer));

                if (checkWinner()) {
                    JOptionPane.showMessageDialog(null, "Игрок " + currentPlayer + " победил!");
                    resetGame();
                    return;
                }

                if (isBoardFull()) {
                    JOptionPane.showMessageDialog(null, "Ничья!");
                    resetGame();
                    return;
                }

                // Переключаем игрока
                currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
            }
        }
    }

    // Метод для проверки победителя
    private static boolean checkWinner() {
        // Проверка строк и столбцов
        for (int i = 0; i < SIZE; i++) {
            if ((board[i][0] == currentPlayer && board[i][1] == currentPlayer && board[i][2] == currentPlayer) ||
                    (board[0][i] == currentPlayer && board[1][i] == currentPlayer && board[2][i] == currentPlayer)) {
                return true;
            }
        }

        // Проверка диагоналей
        if ((board[0][0] == currentPlayer && board[1][1] == currentPlayer && board[2][2] == currentPlayer) ||
                (board[0][2] == currentPlayer && board[1][1] == currentPlayer && board[2][0] == currentPlayer)) {
            return true;
        }

        return false;
    }

    // Метод для проверки, что поле полностью заполнилось (ничья)
    private static boolean isBoardFull() {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                if (board[i][j] == ' ') {
                    return false;
                }
            }
        }
        return true;
    }

    // Метод для сброса игры
    private static void resetGame() {
        // Очищаем игровое поле
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                board[i][j] = ' ';
                buttons[i][j].setText(" ");
                buttons[i][j].setEnabled(true);
            }
        }
        // Сбрасываем текущего игрока
        currentPlayer = 'X';
    }
}
