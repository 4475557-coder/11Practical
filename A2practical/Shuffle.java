import java.util.*;

public class Shuffle {

    static int N = 10; 

   //SlowShuffle
    static int[] slowShuffle(int N) {
        int[] shuffled = new int[N + 1];
        boolean[] isNotPresent = new boolean[N + 1];
        Arrays.fill(isNotPresent, true);

        int i = 0;
        while (i < N - 1) {
            int r = 1 + (int)(Math.random() * N);
            if (isNotPresent[r]) {
                i++;
                shuffled[i] = r;
                isNotPresent[r] = false;
            }
        }
        // Find the last remaining number
        for (int j = 1; j <= N; j++) {
            if (isNotPresent[j]) {
                shuffled[N] = j;
                break;
            }
        }
        return shuffled;
    }

    
    // BIASED SHUFFLE
    
    static int[] biasedShuffle(int N) {
        int[] shuffled = new int[N + 1];
        for (int i = 1; i <= N; i++) shuffled[i] = i;

        for (int i = 1; i <= N; i++) {
            int r = 1 + (int)(Math.random() * N);
            int temp = shuffled[r];
            shuffled[r] = shuffled[i];
            shuffled[i] = temp;
        }
        return shuffled;
    }

    
    //UNBIASED SHUFFLE
    
    static int[] unbiasedShuffle(int N) {
        int[] B = new int[N];
        for (int i = 0; i < N; i++) B[i] = i + 1;

        for (int b = 0; b < N; b++) {
            int r = b + (int)(Math.random() * (N - b));
            int temp = B[b];
            B[b] = B[r];
            B[r] = temp;
        }
        return B;
    }

    
    // BIAS TEST (60000 shuffles)
   
    static void biasTest(String method) {
        Map<String, Integer> D = new HashMap<>();
        int trials = 60000;

        for (int t = 0; t < trials; t++) {
            int[] result = method.equals("biased") ? biasedShuffle(3) : unbiasedShuffle(3);
            String key = "";
            if (method.equals("biased")) {
                key = "" + result[1] + result[2] + result[3];
            } else {
                key = "" + result[0] + result[1] + result[2];
            }
            D.put(key, D.getOrDefault(key, 0) + 1);
        }

        System.out.println("\nBias test for " + method + " shuffle:");
        for (String key : D.keySet()) {
            System.out.println(key + " " + D.get(key));
        }
    }

   
    // MAIN
    
    public static void main(String[] args) {
        System.out.println("Slow Shuffle:");
        System.out.println(Arrays.toString(slowShuffle(N)));

        System.out.println("\nBiased Shuffle:");
        System.out.println(Arrays.toString(biasedShuffle(N)));

        System.out.println("\nUnbiased Shuffle:");
        System.out.println(Arrays.toString(unbiasedShuffle(N)));

        biasTest("biased");
        biasTest("unbiased");
    }
}
