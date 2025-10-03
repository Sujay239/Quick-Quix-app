public class QuizGame {
    static {
        System.out.println("Welcome to the Quiz Game!");
        System.out.println("You will be asked 10 questions.");
        System.out.println("For each question, type the number corresponding to your answer and press Enter.");
        System.out.println("Let's begin!");
        System.out.println("Press Enter to start...");
        try {
            int read = System.in.read();
        } catch (Exception e) {
            // Ignore
        }
    }
    public void start() {
        Questions[] quiz = Questions.createQuiz();
        int score = 0;
        java.util.Scanner scanner = new java.util.Scanner(System.in);

        for (int i = 0; i < quiz.length; i++) {
            Questions question = quiz[i];
            System.out.println("\nQuestion " + (i + 1) + ": " + question.questionText());
            for (String option : question.options()) {
                System.out.println(option);
            }

            int userAnswer = -1;
            while (userAnswer < 1 || userAnswer > question.options().length) {
                System.out.print("Your answer (1-" + question.options().length + "): ");
                if (scanner.hasNextInt()) {
                    userAnswer = scanner.nextInt();
                    if (userAnswer < 1 || userAnswer > question.options().length) {
                        System.out.println("Please enter a valid option number.");
                    }
                } else {
                    System.out.println("Invalid input. Please enter a number.");
                    scanner.next(); // clear invalid input
                }
            }

            if (Questions.isCorrectAnswer(userAnswer, question)) {
                System.out.println("Correct!");
                score++;
            } else {
                System.out.println("Wrong! The correct answer was: " + question.getCorrectOption());
            }
        }

        System.out.println("\nQuiz Over! Your total score is: " + score + " out of " + quiz.length);
        scanner.close();
    }
}
