package array;

public class SumToSingleDigit {
    public static void main(String[] args) {
        int[] arr = {1, 2,3,4,5,6,7,8,9};
        int sum = 0;
        for (int i : arr) {
            sum+=i;
        }

        while(sum > 9) {
            int tempSum = 0;
            while(sum > 9) {
                tempSum += sum % 10;
                sum /= 10;
            }
            sum += tempSum;
        }
        System.out.println("Sum to Single Digit: " + sum);
    }
}
