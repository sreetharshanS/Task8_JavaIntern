import java.util.*;

class Question {
    String question;
    List<String> options;
    char answer;

    Question(String question, List<String> options, char answer) {
        this.question = question;
        this.options = options;
        this.answer = answer;
    }
}

public class QuizApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Question> quiz = new ArrayList<>();

        // Add questions
        quiz.add(new Question("1. What is the capital of India?",
                Arrays.asList("A) New Delhi", "B) London", "C) Rome", "D) Berlin"), 'A'));

        quiz.add(new Question("2. Which language is used for Android development?",
                Arrays.asList("A) Python", "B) Java", "C) Swift", "D) Kotlin"), 'D'));

        quiz.add(new Question("3. Which keyword is used to inherit a class in Java?",
                Arrays.asList("A) implement", "B) extends", "C) inherits", "D) import"), 'B'));

        int score = 0;
        System.out.println("Lets Start The Quiz.......");
        //questions
        for (Question q : quiz) {
            System.out.println("\n" + q.question);
            for (String opt : q.options) {
                System.out.println(opt);
            }

            System.out.print("Your answer: ");
            char ans = Character.toUpperCase(sc.next().charAt(0));

            if (ans == q.answer) {
                System.out.println("Correct!");
                score++;
            } else {
                System.out.println("Wrong! Correct answer: " + q.answer);
            }
        }

        System.out.println("\nYour total score: " + score + "/" + quiz.size());
        sc.close();
    }
}
