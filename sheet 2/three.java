//Write a function to find the factorial of a number using recursion.

import java.util.Scanner;

public class three {
    static int factorial(int n) {
        if (n == 0 || n == 1)
            return 1;
        else
            return n * factorial(n - 1);
    }

    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);

        int n = scn.nextInt();

        int result = factorial(n);

        System.out.println(result);

        scn.close();
    }
}
