//  B. Can you solve Arithmetic Expressions?

import java.util.*;
import java.lang.*;
import java.io.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n= sc.nextInt();
        sc.nextLine();
        for (int k = 0; k <n ; k++) {
            String s=sc.nextLine();
            int i=10;
            String temp1="";
            for (; s.charAt(i) !=' ' ; i++) {
                temp1+=s.charAt(i);
            }
            i++;
            int n1=Integer.parseInt(temp1);
            if (s.charAt(i)=='+')
                System.out.printf("%.6f\n",1.0*n1+getTheNum(i+2,s));
            else if (s.charAt(i)=='-')
                System.out.printf("%.6f\n",1.0*n1-getTheNum(i+=2,s));
            else if (s.charAt(i)=='*')
                System.out.printf("%.6f\n",1.0*n1*getTheNum(i+=2,s));
            else System.out.printf("%.6f\n", 1.0*n1/getTheNum(i+=2,s));
        }
    }
    static int getTheNum(int i,String s){
        String temp="";
        for (; i < s.length(); i++) {
            temp+=s.charAt(i);
        }
        return Integer.parseInt(temp);
    }
}