import java.util.Scanner;

public class TreasureHunt {
    public static void main(String[] args) {
        int health = 100;
        int coins = 0;
        boolean gameOver = false;
        Scanner scanner = new Scanner(System.in);
        System.out.println("===== Welcome to Treasure Hunt! =====");
        System.out.println("Starting Health: " + health);
        System.out.println("Starting Coins: " + coins);
        while (!gameOver) {
            System.out.println("\nWhat will you do?");
            System.out.println("1. Fight");
            System.out.println("2. Search");
            System.out.println("3. Rest");
            System.out.println("4. Check Status");
            System.out.println("5. Quit");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            if (choice == 1) {
                health -= 20;
                coins += 10;
                System.out.println("You fight bravely! Health -20, Coins +10.");
                System.out.println("current health: " + health + " | Current coins: " + coins);
            }
            else if (choice == 2) {
                health -= 10;
                coins += 20;
                System.out.println("You searched and found treasure! Health -10, Coins +20.");
                System.out.println("current health: " + health + " | Current coins: " + coins );
            }
            else if (choice == 3) {
                health += 15;
                coins -= 5;
                System.out.println("You rested and recovered! Health +15, Coins -5.");
                System.out.println("current health: " + health + " | Current coins: " + coins );
            }
            else if (choice == 4) {
                System.out.println("Current Health: " + health + ", Coins: " + coins);
                System.out.println("current health: " + health + " | Current coins: " + coins);
            }
            else if (choice == 5) {
                System.out.println("Thanks for playing! Goodbye Sweetheart!");
                System.out.println("current health: " + health + " | Current coins: " + coins);
                gameOver = true;
            }
            else {
                System.out.println("Invalid choice. Try again.");
            }

            if (!gameOver) {
                if (coins >= 100) {
                    System.out.println("🎉 Congratulations! You collected enough coins to win!");
                    System.out.println("current health: " + health + " | Current coins: " + coins);
                    gameOver = true;
                } else if (health <= 0) {
                    System.out.println("💀 You have no health left. Game Over!");
                    System.out.println("current health: " + health + " | Current coins: " + coins);
                    gameOver = true;
                }
            }
        }
        scanner.close();
}
}

