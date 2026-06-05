public class PascalsTriangle {

    // Method to calculate Pascal's Triangle recursively, C(n, i) and then sum i = 0...n
    public static long pascalRowSumRecursive(int n) {

        long sum = 0;
        for (int i = 0; i <= n; i++) {
            sum += binomialRecursive(n, i);
        }
        return sum;
    }

    private static long binomialRecursive(int n, int i) {

        if (i == 0 || i == n) {
            return 1;
        }

        // Computed incrementally instead of using factorials to fix overflow issue
        long coeff = 1;
        for (int j = 1; j <= i; j++) {
            coeff = coeff * (n - j + 1) / j;
        }
                //factorial(n) / (factorial(i) * factorial(n - i));
        return coeff;
    }

    /*
    Originally tried factorial method to combat stack overflow issue,
    however created a different issue and wanted to keep in the progress.

    private static long factorial(long n) {
        if (n == 0 || n == 1) {
            return 1;
        }

        return n * factorial(n - 1);
    }
     */

    // Method to build the row coefficients and sum them up at the end.
    public static long pascalRowSumIterative(int n) {
        long coefficient = 1;
        long sum = 1;

        for (int i = 1; i <= n; i++) {
            coefficient = coefficient * (n - i + 1) / i;
            sum += coefficient;
        }
        return sum;
    }

    private static long measureRunTime(String method, int input) {
        long startTime, endTime;

        if (method.equals("recursive")) {

            startTime = System.nanoTime();

            pascalRowSumRecursive(input);

            endTime = System.nanoTime();
        } else {

            startTime = System.nanoTime();

            pascalRowSumIterative(input);

            endTime = System.nanoTime();
        }

        return endTime - startTime;
    }

    //
    public static void printTable() {
        int [] inputs = {5, 10, 15, 20, 25, 30};

        String border =
                "+------------------------------+------------+----------------------+----------------+";

        System.out.println(border);

        System.out.printf("| %-28s | %-10s | %-20s | %-14s |%n",
                "Method",
                "Input (n)",
                "Result",
                "Time (ns)");

        System.out.println(border);

        for (int n : inputs) {
            long recursiveTime = measureRunTime("recursive", n);
            long recursiveResult = pascalRowSumRecursive(n);

            System.out.printf("| %-28s | %-10d | %-20d | %-14d |%n",
                    "pascalRowSumRecursive",
                    n, recursiveResult, recursiveTime);

            long iterativeTime = measureRunTime("iterative", n);
            long iterativeResult = pascalRowSumIterative(n);

            System.out.printf("| %-28s | %-10d | %-20d | %-14d |%n",
                    "pascalRowSumIterative",
                    n, iterativeResult, iterativeTime);

            System.out.println(border);
        }

        System.out.println();
    }
}
