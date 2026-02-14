//  F. An Ancient Sorting Algorithm

import java.util.*;
import java.lang.*;
import java.io.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int length= sc.nextInt();
        int[] arr= new int[length];
        for (int i = 0; i <length ; i++) {
            arr[i]=sc.nextInt();
        }
        for (int i = 0; i <length -1; i++) {
            for (int j = 0; j <length-i ; j++) {
                if (!(j+1>=length)&&arr[j]>arr[j+1]&&
                        (arr[j]%2==0&&arr[j+1]%2==0||
                                arr[j]%2==1&&arr[j+1]%2==1)){
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }
        for (int i = 0; i <length ; i++) {
            if (i==length-1) System.out.print(arr[i]);
            else System.out.print(arr[i]+" ");
        }
    }
}