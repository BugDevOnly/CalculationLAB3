public class MinMaxFinder {
    public static void main(String[] args) {
        System.out.println("--- Finding Min and Max from 10 random numbers (1-100) ---");

        int count = 0;
        int minSmith = 101;
        int maxSmith = 0;

        while (count < 10) {
            int randomNumber = (int) (Math.random() * 100) + 1;
            System.out.println("Number " + (count + 1) + ": " + randomNumber);

            if (randomNumber < minSmith) {
                minSmith = randomNumber;
            }

            if (randomNumber > maxSmith) {
                maxSmith = randomNumber;
            }

            count++;
        }

        System.out.println("Smallest number: " + minSmith);
        System.out.println("Largest number: " + maxSmith);
        System.out.println("--- End of program ---");
    }
}