import java.util.Scanner;

public class Snake {

    static int x, y;
    static final int SIZE = 10;
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {
            showMenu();
            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    startGame();
                    break;
                case 2:
                    System.out.println("Вихід з програми.");
                    return;
                default:
                    System.out.println("Невірний вибір!");
            }
        }
    }

    static void showMenu() {
        System.out.println("\n=== МЕНЮ ГРИ ===");
        System.out.println("1. Почати гру");
        System.out.println("2. Вихід");
        System.out.print("Оберіть пункт: ");
    }

    static void startGame() {
        x = 5;
        y = 5;

        while (true) {
            drawField();

            System.out.print("Рухатись (W/A/S/D): ");
            char move = scanner.next().toUpperCase().charAt(0);

            switch (move) {
                case 'W': y--; break;
                case 'S': y++; break;
                case 'A': x--; break;
                case 'D': x++; break;
                default:
                    System.out.println("Неправильна клавіша");
                    continue;
            }

            if (x < 0 || x >= SIZE || y < 0 || y >= SIZE) {
                System.out.println("Гра закінчена!");
                break;
            }
        }
    }

    static void drawField() {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                if (i == y && j == x)
                    System.out.print("O ");
                else
                    System.out.print(". ");
            }
            System.out.println();
        }
    }
}
