//  A. Odd or Even?

import java.util.*;
import java.lang.*;
import java.io.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n= sc.nextInt();
        int [] arr=new int[n];
        for (int i = 0; i <n ; i++) {
            arr[i]=sc.nextInt();
        }
        for (int i = 0; i <n ; i++) {
            if (arr[i]%2==0)
                System.out.println(arr[i]+" is an Even number.");
            else System.out.println(arr[i]+" is an Odd number.");
        }
    }
}