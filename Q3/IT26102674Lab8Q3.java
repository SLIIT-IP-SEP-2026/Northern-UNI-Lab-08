import java.util.Scanner;

public class IT26102674Lab8Q3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] numbers = new int[6];

        for (int i = 0; i < numbers.length; i++) {
            while (true) {
                System.out.print("Enter a Positive Number (" + (i + 1) + "/6): ");
                int num = scanner.nextInt();
                if (num > 0) {
                    numbers[i] = num;
                    break;
                } else {
                    System.out.println("Error: Please Enter ONLY Positive Numbers");
                }
            }
        }

        int max = numbers[0];
        System.out.println("\nArray Contents:");
        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i] + " ");
            if (numbers[i] > max) {
                max = numbers[i];
            }
        }
        System.out.println("\n\nThe Maximum Number Entered: " + max);

        scanner.close();
    }
}
