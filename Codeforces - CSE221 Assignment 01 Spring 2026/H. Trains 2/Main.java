//  H. Trains 2

import java.lang.*;
import java.io.*;

public class Main {
    static int order(char c) {
        if (Character.isLowerCase(c)) return c - 'a';
        else return 26 + (c - 'A');
    }
    static int spLexi(String s1, String s2) {
        int n = Math.min(s1.length(), s2.length());
        for (int i = 0; i < n; i++) {
            if (s1.charAt(i) != s2.charAt(i))
                return order(s1.charAt(i)) - order(s2.charAt(i));
        }
        return s1.length() - s2.length();
    }
    static String ext(String s) {
        int i = 0;
        int len = s.length();
        while (i < len && s.charAt(i) != ' ')
            i++;
        return s.substring(0, i);
    }
    public static void main(String[] args) throws Exception {

        long start = System.nanoTime();
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine().trim());

        int [] time= new int[n];
        String[] s = new String[n];

        for (int i = 0; i < n; i++) {
            String s2=br.readLine();
            s[i] = s2;

            int len = s2.length();
            int val = 0;
            int m = 1;

            for (int j = len - 1; j >= 0 && j >= len - 5; j--) {
                char c = s2.charAt(j);
                if (c != ':') {
                    val += (c - '0') * m;
                    m *= 10;
                }
            }

            time[i] = val;
        }

        for (int i = 0; i < s.length; i++) {
            int idx = i;
            for (int j = i + 1; j < s.length; j++) {
                String s_j = ext(s[j]), s_idx = ext(s[idx]);
                int res = spLexi(s_j, s_idx);
                if (res < 0 || (res == 0 && time[j] > time[idx])) {
                    idx = j;
                }
            }

            if (idx != i) {
                String targetS = s[idx];
                int targetT = time[idx];
                for (int k = idx; k > i; k--) {
                    s[k] = s[k - 1];
                    time[k] = time[k - 1];
                }
                s[i] = targetS;
                time[i] = targetT;
            }
        }

        for (int i = 0; i <n ; i++) {
            System.out.println(s[i]);
        }
    }
}