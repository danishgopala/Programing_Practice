package arrays;

public class FindLargest {
    public static int findLargest(int[] numbers) {
        if (numbers == null || numbers.length == 0) {
            throw new IllegalArgumentException("Array must contain at least one value.");
        }

        int largest = numbers[0];

        for (int number : numbers) {
            if (number > largest) {
                largest = number;
            }
        }

        return largest;
    }

    public static void main(String[] args) {
        int[] numbers = {4, 8, 2, 9, 1};
        System.out.println(findLargest(numbers));
    }
}
