// Small programs I practiced while learning Java basics

public class JavaPrograms {

    // 1. Even or odd
    static String checkEvenOdd(int num) {
        if (num % 2 == 0) {
            return "Even";
        } else {
            return "Odd";
        }
    }

    // 2. Factorial of a number
    static int factorial(int num) {
        int result = 1;
        for (int i = 1; i <= num; i++) {
            result = result * i;
        }
        return result;
    }

    // 3. Check prime number
    static boolean isPrime(int num) {
        if (num < 2) {
            return false;
        }
        for (int i = 2; i < num; i++) {
            if (num % i == 0) {
                return false;
            }
        }
        return true;
    }

    // 4. Reverse a string
    static String reverseString(String text) {
        String reversed = "";
        for (int i = text.length() - 1; i >= 0; i--) {
            reversed = reversed + text.charAt(i);
        }
        return reversed;
    }

    // 5. Largest number in an array
    static int largestNumber(int[] numbers) {
        int largest = numbers[0];
        for (int num : numbers) {
            if (num > largest) {
                largest = num;
            }
        }
        return largest;
    }

    public static void main(String[] args) {
        System.out.println(checkEvenOdd(10));
        System.out.println(factorial(5));
        System.out.println(isPrime(7));
        System.out.println(reverseString("java"));
        int[] numbers = {4, 9, 2, 15, 7};
        System.out.println(largestNumber(numbers));
    }
}
