//  E. Reverse Sorting

import java.util.*;
import java.lang.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int length=sc.nextInt();
        int[] arr= new int[length];
        for (int i = 0; i <length ; i++) {
            arr[i]=sc.nextInt();
        }
        StringBuilder sb = new StringBuilder();
        int count=0;
        for (int i = 0; i <arr.length/2 ; i++) {
            for (int j = 0; j <arr.length-i ; j++) {
                if ( !(j+2>= arr.length)&& arr[j]>arr[j+2]){
                    int temp=arr[j];
                    arr[j]=arr[j+2];
                    arr[j+2]=temp;
                    count++;
                    sb.append(j + 1).append(" ").append(j + 3).append("\n");
                }
            }
            for (int j = 1; j <arr.length-i ; j++) {
                if ( !(j+2>= arr.length)&&arr[j]>arr[j+2]){
                    int temp=arr[j];
                    arr[j]=arr[j+2];
                    arr[j+2]=temp;
                    count++;
                    sb.append(j + 1).append(" ").append(j + 3).append("\n");
                }
            }
        }
        String s2="YES";
        for (int i = 0; i <arr.length-1 ; i++) {
            if (arr[i]>arr[i+1]){
                s2="NO";
            }
        }
        if (s2.equals("YES"))
            System.out.println(s2+"\n"+count+"\n"+sb);
        else System.out.println(s2);
    }
}