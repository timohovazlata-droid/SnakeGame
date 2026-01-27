import java.util.Scanner;
import java.util.Random;

public class Snake {

    static final int SIZE = 15;
    static int length;
    static int score;

    static int[] x = new int[SIZE * SIZE];
    static int[] y = new int[SIZE * SIZE];

    static int foodX, foodY;

    static Scanner scanner = new Scanner(System.in);
    static Random random = new Random();

    public static void main(String[] args) {

        while (true) {
            showMenu();
            int choice = scanner.nextInt();

            if (choice == 1) {
                startGame();
            } else if (choice == 2) {
                System.out.println("Вихід з програми.");
                return;
            } else {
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
        length = 3;
        score = 0;

        for (int i = 0; i < length; i++) {
            x[i] = 7 - i;
            y[i] = 7;
        }

        spawnFood();

        while (true) {
            drawField();

            System.out.print("Рухатись (W/A/S/D): ");
            char move = scanner.next().toUpperCase().charAt(0);

            moveSnake(move);

            if (x[0] == foodX && y[0] == foodY) {
                length++;
                score += 10;
                spawnFood();
            }

            if (x[0] < 0 || x[0] >= SIZE ||
                    y[0] < 0 || y[0] >= SIZE ||
                    checkSelfCollision()) {

                System.out.println("Гра закінчена!");
                System.out.println("Ваш рахунок: " + score);
                break;
            }
        }
    }

    static void moveSnake(char move) {
        for (int i = length; i > 0; i--) {
            x[i] = x[i - 1];
            y[i] = y[i - 1];
        }

        switch (move) {
            case 'W': y[0]--; break;
            case 'S': y[0]++; break;
            case 'A': x[0]--; break;
            case 'D': x[0]++; break;
            default:
                System.out.println("Неправильна клавіша");
        }
    }

    static boolean checkSelfCollision() {
        for (int i = 1; i < length; i++) {
            if (x[0] == x[i] && y[0] == y[i]) {
                return true;
            }
        }
        return false;
    }

    static void spawnFood() {
        boolean onSnake;
        do {
            onSnake = false;
            foodX = random.nextInt(SIZE);
            foodY = random.nextInt(SIZE);

            for (int i = 0; i < length; i++) {
                if (x[i] == foodX && y[i] == foodY) {
                    onSnake = true;
                    break;
                }
            }
        } while (onSnake);
    }

    static void drawField() {
        System.out.println("Score: " + score);

        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {

                boolean printed = false;

                for (int k = 0; k < length; k++) {
                    if (x[k] == j && y[k] == i) {
                        System.out.print(k == 0 ? "O " : "o ");
                        printed = true;
                        break;
                    }
                }

                if (!printed) {
                    if (foodX == j && foodY == i)
                        System.out.print("X ");
                    else
                        System.out.print(". ");
                }
            }
            System.out.println();
        }
    }
}
