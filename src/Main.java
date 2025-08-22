public class Main {
    public static void main(String[] args) {
        int[] numbers = {1, 2, 5, 6, 7, 8};
        int target = 11;

        int left = 0, right = numbers.length - 1;

        while (left < right) {
            int sum = numbers[left] + numbers[right];
            if (sum == target) {
                System.out.println(numbers[left] + " + " + numbers[right] + " = " + target);
                return;
            } else if (sum < target) {
                left++;
            } else {
                right--;
            }
        }

        System.out.println("Hech qanday juftlik topilmadi.");
    }
}
