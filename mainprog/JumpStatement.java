public class JumpStatement{
    public static void main(String[] args) {

        System.out.println("Demonstrating break, continue, and return:");

        for (int i = 1; i <= 10; i++) {

            if (i == 3) {
                System.out.println("Continue at i = " + i);  // skip this iteration
                continue;
            }

            if (i == 6) {
                System.out.println("Break at i = " + i);  // exit the loop
                break;
            }

            if (i == 5) {
                System.out.println("Return at i = " + i);  // exit the method
                return;
            }

            System.out.println("Value: " + i);
        }
        System.out.println("End of loop");
    }
}
