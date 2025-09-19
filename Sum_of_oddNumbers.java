public class Sum_of_oddNumbers {
    public static void main(String[] args) {
        System.out.println("The sum of odd numbers between 1 to 100 are:");
        int sum = 0;
        for (int i = 1; i <= 100; i++) {
            if (i % 2 != 0) {
                sum += i;
            }
        }
        System.out.println("Sum: " + sum);

    }
}
