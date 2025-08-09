import java.util.Scanner;

public class Main {
    public static boolean trianglePossible(int a, int b, int c) {
        return a + b > c && a + c > b && b + c > a;
    }

    public static String solve(int[] sticks) {
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                if (i != j) {
                    for (int k = 0; k < 4; k++) {
                        if (i != k && j != k) {
                            if (trianglePossible(sticks[i], sticks[j], sticks[k])) {
                                return "TRIANGLE";
                            }
                        }
                    }
                }
            }
        }
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                if (i != j) {
                    for (int k = 0; k < 4; k++) {
                        if (i != k && j != k) {
                            if (sticks[i] + sticks[j] == sticks[k] || sticks[i] + sticks[k] == sticks[j] || sticks[j] + sticks[k] == sticks[i]) {
                                return "SEGMENT";
                            }
                        }
                    }
                }
            }
        }
        return "IMPOSSIBLE";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] sticks = new int[4];
        for (int i = 0; i < 4; i++) {
            sticks[i] = sc.nextInt();
        }
        System.out.println(solve(sticks));
    }
}


