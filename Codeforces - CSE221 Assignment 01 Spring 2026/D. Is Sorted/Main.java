//  D. Is Sorted?

import java.util.*;
import java.lang.*;
import java.io.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        for (int i = 0; i <n ; i++) {
            int[] arr= new int[sc.nextInt()];
            String s="YES";
            for (int j = 0; j <arr.length ; j++) {
                arr[j]=sc.nextInt();
                if (j!=0 && arr[j-1]>arr[j]) s="NO";
            }
            System.out.println(s);
        }
    }
}