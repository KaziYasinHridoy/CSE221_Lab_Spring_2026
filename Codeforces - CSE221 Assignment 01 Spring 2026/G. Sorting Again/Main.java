//  G. Sorting Again??

import java.util.*;
import java.lang.*;
import java.io.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int turns=sc.nextInt();
        //each turn
        for (int i = 0; i < turns; i++) {
            int swaps=0;
            int length=sc.nextInt();
            int[] id=new int[length];
            int[] marks=new int[length];
            for (int j = 0; j <length ; j++) {
                id[j]=sc.nextInt();
            }
            for (int j = 0; j <length ; j++) {
                marks[j]=sc.nextInt();
            }
            for (int j = 0; j <length ; j++) {
                int idx=j;
                for (int k = j+1; k <length ; k++) {
                    if (marks[k] > marks[idx] ||
                            (marks[k] == marks[idx] && id[k] < id[idx])) {
                        idx = k;
                    }
                }
                int temp=id[j];
                id[j]=id[idx];
                id[idx]=temp;

                temp=marks[j];
                marks[j]=marks[idx];
                marks[idx]=temp;
                if (idx!=j) swaps++;
            }
            System.out.println("Minimum swaps: "+swaps);
            for (int j = 0; j <length ; j++) {
                System.out.println("ID: "+id[j]+" Mark: "+marks[j]);
            }
        }
    }
}