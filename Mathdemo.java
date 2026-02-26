public class Mathdemo {

    public static int min(int a, int b) {
        return (a < b) ? a : b;
    }
    public static int max(int a, int b) {
        return (a > b) ? a : b;
    }
    public static int sum(int[] args) {
        int total = 0;
        for (int num : args) {
            total += num;
        }
        return total;
    }
    public static float mean(int[] args) {
        if (args.length == 0) {
            return 0;
        }
        return (float) sum(args) / args.length;
    }
    public static int factorial(int n) {
        int result = 1;
        for (int i = 1; i <= n; i++) {
            result *= i;
        }
        return result;
    }

    public static void main(String[] args) {
        int[] numbers = {2, 4, 6, 8};

        System.out.println( min(10, 5));
        System.out.println( max(10, 5));
        System.out.println(sum(numbers));
        System.out.println(mean(numbers));
        System.out.println(factorial(5));
    }
}