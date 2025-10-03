public record Questions(String questionText, String[] options, int correctOptionIndex) {

    public String getCorrectOption() {
        return options[correctOptionIndex];
    }

    public static boolean isCorrectAnswer(int userAnswerIndex, Questions question) {
        return userAnswerIndex == question.correctOptionIndex() + 1; // +1 because user answers are 1-based
    }

    public static Questions[] createQuiz() {
        return new Questions[]{
                //10 sample questions
                new Questions("What is the capital of France?", new String[]{"1. Berlin", "2. Madrid", "3. Paris", "4. Rome"}, 2),
                new Questions("Which planet is known as the Red Planet?", new String[]{"1. Earth", "2. Mars", "3. Jupiter", "4. Saturn"}, 1),
                new Questions("Who wrote 'To Kill a Mockingbird'?", new String[]{"1. Harper Lee", "2. Mark Twain", "3. Ernest Hemingway", "4. F. Scott Fitzgerald"}, 0),
                new Questions("What is the largest ocean on Earth?", new String[]{"1. Atlantic Ocean", "2. Indian Ocean", "3. Arctic Ocean", "4. Pacific Ocean"}, 3),
                new Questions("What is the chemical symbol for gold?", new String[]{"1. Au", "2. Ag", "3. Fe", "4. Pb"}, 0),
                new Questions("Who painted the Mona Lisa?", new String[]{"1. Vincent van Gogh", "2. Pablo Picasso", "3. Leonardo da Vinci", "4. Claude Monet"}, 2),
                new Questions("What is the smallest prime number?", new String[]{"1. 0", "2. 1", "3. 2", "4. 3"}, 2),
                new Questions("Which element has the atomic number 1?", new String[]{"1. Helium", "2. Hydrogen", "3. Oxygen", "4. Carbon"}, 1),
                new Questions("What is the hardest natural substance on Earth?", new String[]{"1. Gold", "2. Iron", "3. Diamond", "4. Platinum"}, 2),
                new Questions("Who is known as the 'Father of Computers'?", new String[]{"1. Charles Babbage", "2. Alan Turing", "3. John von Neumann", "4. Steve Jobs"}, 0)
        };
    }

}
