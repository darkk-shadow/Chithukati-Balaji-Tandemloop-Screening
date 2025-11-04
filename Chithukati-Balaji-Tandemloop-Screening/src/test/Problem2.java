package test;

import java.util.Scanner;

public class Problem2 {
 public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);
     try {
         System.out.print("Enter a (positive integer): ");
         int a = sc.nextInt();
         if (a <= 0) {
             System.out.println();
             return;
         }
         StringBuilder sb = new StringBuilder();
         int val = 1;
         for (int i = 0; i < a; i++) {
             sb.append(val);
             if (i < a - 1) sb.append(", ");
             val += 2;
         }
         System.out.println(sb.toString());
     } finally {
         sc.close();
     }
 }
}

