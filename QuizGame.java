import java.util.*;
import java.util.concurrent.*;

public class QuizGame {
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n==== Welcome to the Java Quiz Game ====");
            System.out.println("1. Take Quiz");
            System.out.println("2. Exit");
            System.out.print("Choose an option: ");
            String choice = scanner.nextLine();

            if (choice.equals("1")) {
                startQuiz();
            } else if (choice.equals("2")) {
                System.out.println("Thank you for playing. Goodbye!");
                break;
            } else {
                System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private static void startQuiz() {
        System.out.println("\nSelect Difficulty Level:");
        System.out.println("1. Easy (10 seconds per question)");
        System.out.println("2. Medium (15 seconds per question)");
        System.out.println("3. Hard (20 seconds per question)");
        System.out.print("Enter your choice: ");
        int level = Integer.parseInt(scanner.nextLine());

        int timeLimit;
        List<Question> questions;

        switch (level) {
            case 1:
                timeLimit = 10;
                questions = QuestionBank.getEasyQuestions();
                break;
            case 2:
                timeLimit = 15;
                questions = QuestionBank.getMediumQuestions();
                break;
            case 3:
                timeLimit = 20;
                questions = QuestionBank.getHardQuestions();
                break;
            default:
                System.out.println("Invalid level. Returning to menu.");
                return;
        }

        runQuiz(questions, timeLimit);
    }

    private static void runQuiz(List<Question> questions, int timeLimit) {
        int score = 0;
        int answered = 0;
        int skipped = 0;

        ExecutorService executor = Executors.newSingleThreadExecutor();

        for (int i = 0; i < questions.size(); i++) {
            Question q = questions.get(i);
            System.out.println("\nQ" + (i + 1) + ": " + q.getQuestion());
            List<String> choices = q.getChoices();
            for (int j = 0; j < choices.size(); j++) {
                System.out.println((j + 1) + ". " + choices.get(j));
            }

            // Print answer prompt on separate line
            System.out.println("Your answer (1-4): ");
            
            Callable<String> inputTask = () -> scanner.nextLine();
            Future<String> future = executor.submit(inputTask);

            String userInput = null;
            boolean answeredInTime = false;

            for (int t = timeLimit; t >= 0; t--) {
                // Move cursor up 2 lines to print timer
                System.out.print("\033[2A"); // move up
                System.out.print("\033[2K"); // clear line
                System.out.println("Time left: " + t + "s"); // timer line
                System.out.print("\033[1B"); // move down to answer line
                System.out.flush();

                if (future.isDone()) {
                    try {
                        userInput = future.get();
                        answeredInTime = true;
                    } catch (Exception e) {}
                    break;
                }

                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {}
            }

            if (!answeredInTime) {
                future.cancel(true);
                System.out.println("Time up! Moving to next question.");
                skipped++;
                continue;
            }

            try {
                int ans = Integer.parseInt(userInput.trim()) - 1;
                if (ans == q.getCorrectChoice()) {
                    System.out.println("Correct!");
                    score++;
                } else {
                    System.out.println("Wrong! Correct answer: " + (q.getCorrectChoice() + 1));
                }
                answered++;
            } catch (Exception e) {
                System.out.println("Invalid input. Skipped.");
                skipped++;
            }
        }

        executor.shutdownNow();

        System.out.println("\n===== Quiz Finished =====");
        System.out.println("Questions answered: " + answered);
        System.out.println("Questions skipped: " + skipped);
        System.out.println("Final Score: " + score + "/" + questions.size());
    }
}
