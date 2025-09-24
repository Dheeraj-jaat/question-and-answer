import java.util.Scanner;

public class SimpleQuiz {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Questions, options, and correct answers
        String[] questions = {
                "1. What is the capital of France?",
                "2. What is 5 + 3?",
                "3. Which color is a mix of red and blue?"
        };

        String[][] options = {
                {"a) Berlin", "b) Paris", "c) Madrid", "d) Rome"},
                {"a) 5", "b) 7", "c) 8", "d) 9"},
                {"a) Green", "b) Purple", "c) Orange", "d) Yellow"}
        };

        char[] answers = {'b', 'c', 'b'};

        int score = 0;

        // Ask each question
        for (int i = 0; i < questions.length; i++) {
            System.out.println(questions[i]);

            for (int j = 0; j < options[i].length; j++) {
                System.out.println(options[i][j]);
            }

            System.out.print("Your answer (a/b/c/d): ");
            char userAnswer = input.next().toLowerCase().charAt(0);

            if (userAnswer == answers[i]) {
                System.out.println("✅ Correct!\n");
                score++;
            } else {
                System.out.println("❌ Wrong! The correct answer was: " + answers[i] + "\n");
            }
        }

        // Final result
        System.out.println("Quiz Finished!");
        System.out.println("Your Score: " + score + "/" + questions.length);
    }
}