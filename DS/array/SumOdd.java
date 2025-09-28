package array;

import java.util.Arrays;

public class SumOdd {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,7,8,9};
        int sum = Arrays.stream(arr)
                .filter(num -> num%2 != 0)
                .sum();
        System.out.println("Sum of Odd Numbers: " + sum);
    }
}
