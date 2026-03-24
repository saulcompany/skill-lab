// factorial of a user given number using recursion
public class Index {
    public static void main(String[] args) {
        int number = 5; // You can change this to any number you want
        int result = factorial(number);
        System.out.println("The factorial of " + number + " is: " + result);
    }

    public static int factorial(int n) {
        if (n == 0 || n == 1) {
            return 1; // Base case: factorial of 0 or 1 is 1
        }
        return n * factorial(n - 1); // Recursive case
    }
}