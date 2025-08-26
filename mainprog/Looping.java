import java.util.Scanner;

public class Looping {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of terms: ");
        int n = sc.nextInt();

        int first = 1, second = 2;

        System.out.println("Fibonacci Series up to " + n + " terms:");

        for (int i = 1; i <= n; i++) {
            System.out.print(first + " ");

            // Calculate next number
            int next = first + second;
            first = second;
            second = next;
        }

        sc.close();  
    }
}
