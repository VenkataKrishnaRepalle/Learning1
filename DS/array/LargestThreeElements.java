package array;

public class LargestThreeElements {
    public static void main(String[] args) {
        int[] arr = {10, 4, 3, 50, 23, 90};
        findLargestThreeElements(arr);
    }

    private static void findLargestThreeElements(int[] arr) {
        int first = Integer.MIN_VALUE, second = Integer.MIN_VALUE, third = Integer.MIN_VALUE;
        for (int num : arr) {
            if(num > first) {
                third = second;
                second = first;
                first = num;
            } else if(num > second) {
                third = second;
                second = num;
            }
            else if(num > third) {
                third = num;
            }
        }
        System.out.println("First: " + first);
        System.out.println("Second: " + second);
        System.out.println("Third: " + third);
    }
}
