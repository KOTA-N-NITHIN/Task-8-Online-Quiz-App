import java.util.*;

public class QuizApp {
    public static void main(String[] args) {
        List<Question> questions = createQuestions();
        int score = 0;
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Welcome to the Java Quiz ===");
        System.out.println("Choose the correct option (1-4). Good luck!");

        for (Question q : questions) {
            q.display();
            System.out.print("Your answer: ");
            int answer;
            try {
                answer = Integer.parseInt(scanner.nextLine());
                if (q.isCorrect(answer)) {
                    System.out.println("✅ Correct!");
                    score++;
                } else {
                    System.out.println("❌ Wrong!");
                }
            } catch (Exception e) {
                System.out.println("❌ Invalid input. Skipped.");
            }
        }

        System.out.println("\n=== Quiz Complete ===");
        System.out.println("Your Score: " + score + "/" + questions.size());
    }

    private static List<Question> createQuestions() {
        List<Question> list = new ArrayList<>();

        list.add(new Question(
            "What does JVM stand for?",
            new String[]{"Java Variable Method", "Java Virtual Machine", "Just Virtual Module", "Java Verified Manager"},
            2
        ));

        list.add(new Question(
            "Which keyword is used to inherit a class in Java?",
            new String[]{"implement", "inherits", "extends", "include"},
            3
        ));

        list.add(new Question(
            "Which of these is not a Java access modifier?",
            new String[]{"public", "protected", "friendly", "private"},
            3
        ));

        list.add(new Question(
            "What is the size of an int variable in Java?",
            new String[]{"4 bytes", "2 bytes", "8 bytes", "Depends on system"},
            1
        ));

        list.add(new Question(
            "Which method is the entry point of a Java program?",
            new String[]{"start()", "run()", "main()", "init()"},
            3
        ));

        return list;
    }
}