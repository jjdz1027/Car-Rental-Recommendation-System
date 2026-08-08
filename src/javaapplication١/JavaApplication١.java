package llab3ds;

public class Llab3DS{

    public static void main(String[] args) {
        
          int[] testSizes = {10, 100, 1000, 10000};

        for (int n : testSizes) {
            System.out.println("N = " + n);
            measureExecutionTime(() -> Ex1(n), "Ex1");
            measureExecutionTime(() -> Ex2(n), "Ex2");
            measureExecutionTime(() -> Ex3(n), "Ex3");
            measureExecutionTime(() -> Ex4(n), "Ex4");
            measureExecutionTime(() -> Ex5(n), "Ex5");
            measureExecutionTime(() -> Ex6(n), "Ex6");
            System.out.println("--------------------------------");
        }
    }

    private static void measureExecutionTime(Runnable function, String functionName) {
        long startTime = System.nanoTime();
        function.run();
        long endTime = System.nanoTime();
        double duration = (endTime - startTime) / 1_000_000_000.0; // from nano sec to sec
        System.out.printf("%s execution time: %.6f seconds%n", functionName, duration);
    }

    public static void Ex1(int n) {
        int a = 0;
        for (int i = 0; i < n; i++) {
            a += i;
        }
    }

    public static void Ex2(int n) {
        int a = 0;
        for (int i = 0; i < n; i += 2) {
            a += i;
        }
    }

    public static void Ex3(int n) {
        int a = 0;
        for (int i = 0; i < n * n; i++) {
            a += i;
        }
    }

    public static void Ex4(int n) {
        int a = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j <= i; j++) {
                a += i;
            }
        }
    }

    public static void Ex5(int n) {
        int a = 0;
        for (int i = 0; i < n * n; i++) {
            a += i * (i + 1) / 2; 
        }
    }

    public static void Ex6(int n) {
        int a = 0, k = 1;
        for (int i = 0; i < n; i++) {
            a += (k * (k + 1)) / 2;
            k = k * 2;
        }
        
    }
}