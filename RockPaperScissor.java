import java.util.Scanner;
import java.util.Random;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.DayOfWeek;

public class RockPaperScissor {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        boolean playAgain = true;
        String playerName = "Jyotshna Panigrahy"; // Change your name if needed

        System.out.println("===== ROCK-PAPER-SCISSORS GAME =====");
        System.out.println("Player: " + playerName);

        while (playAgain) {
            System.out.println("\nChoose your move:");
            System.out.println("1. Rock");
            System.out.println("2. Paper");
            System.out.println("3. Scissors");
            System.out.print("Enter your choice (1-3): ");
            int playerChoice = sc.nextInt();

            String[] moves = {"Rock", "Paper", "Scissors"};
            int computerChoice = rand.nextInt(3);

            System.out.println("Computer chose: " + moves[computerChoice]);

            String result = "";

            // Determine winner
            if (playerChoice == computerChoice + 1) { // e.g. 1 vs 0
                result = "It's a Tie!";
            } else if ((playerChoice == 1 && computerChoice == 2) ||
                       (playerChoice == 2 && computerChoice == 3) ||
                       (playerChoice == 3 && computerChoice == 1)) {
                result = "Computer Wins!";
            } else if ((playerChoice == 1 && computerChoice == 3) ||
                       (playerChoice == 2 && computerChoice == 1) ||
                       (playerChoice == 3 && computerChoice == 2)) {
                result = "You Win!";
            } else {
                result = "Invalid Choice!";
            }

            System.out.println(result);

            // Save result to file with date, time, and day
            LocalDateTime now = LocalDateTime.now();
            DateTimeFormatter timeFormat = DateTimeFormatter.ofPattern("HH:mm:ss");
            String time = timeFormat.format(now);
            String date = now.toLocalDate().toString();
            DayOfWeek day = now.getDayOfWeek();

            try (FileWriter fw = new FileWriter("rps_game_history.txt", true)) {
                fw.write(playerName + " - " + date + " " + day + " " + time + 
                         " - Player: " + (playerChoice>=1 && playerChoice<=3 ? moves[playerChoice-1] : "Invalid") +
                         ", Computer: " + moves[computerChoice] + " - Result: " + result + "\n");
            } catch (IOException e) {
                System.out.println("Error saving game history.");
            }

            // Ask to play again
            System.out.print("Do you want to play again? (yes/no): ");
            String response = sc.next();
            if (!response.equalsIgnoreCase("yes")) {
                playAgain = false;
                System.out.println("Thanks for playing! Check 'rps_game_history.txt' to see all games.");
            }
        }

        sc.close();
    }
}
