import java.util.*;

class Question {
    String question;
    List<String> options;
    int correctAnswer; // index of correct answer

    Question(String question, List<String> options, int correctAnswer) {
        this.question = question;
        this.options = options;
        this.correctAnswer = correctAnswer;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Question> questions = new ArrayList<>();

        // Add questions
        questions.add(new Question(
                "1. What are Java loops?",
                Arrays.asList("a) Repetition structures", "b) Data types", "c) Keywords", "d) Exceptions"),
                0
        ));
        questions.add(new Question(
                "2. What is enhanced for-loop?",
                Arrays.asList("a) Used for objects only", "b) Simplified loop for arrays/collections",
                        "c) Infinite loop", "d) None"),
                1
        ));
        questions.add(new Question(
                "3. What is an ArrayList?",
                Arrays.asList("a) Fixed size array", "b) Resizable array class", "c) A map", "d) A loop"),
                1
        ));

        int score = 0;

        // Shuffle questions for randomness
        Collections.shuffle(questions);

        for (Question q : questions) {
            System.out.println("\n" + q.question);
            for (int i = 0; i < q.options.size(); i++) {
                System.out.println((i + 1) + ". " + q.options.get(i));
            }
            System.out.print("Enter your choice (1-4): ");
            int ans = sc.nextInt() - 1;

            if (ans == q.correctAnswer) {
                System.out.println("✅ Correct!");
                score++;
            } else {
                System.out.println("❌ Wrong! Correct answer is: " + q.options.get(q.correctAnswer));
            }
        }

        System.out.println("\nQuiz Completed!");
        System.out.println("Your Score: " + score + " / " + questions.size());
        sc.close();
    }
}
