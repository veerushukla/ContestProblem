package com.ContestProblem;

import java.util.Scanner;

public class Prob08 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        for (int i = 0; i < t; i++) {
            int n = sc.nextInt();
            long x = sc.nextLong();
            long []arr = new long[n];
            long prev = 0;
            String []out = new String[n];
            for (int j = 0; j < n; j++) {
                arr[j] = sc.nextLong();
            }
            for (int j = 0; j < arr.length; j++) {

                if (arr[j] >= prev) {
                    prev = arr[j];
                    out[j] = "-";
                }
                else if (arr[j] + x >= prev) {
                    prev = arr[j] + x;
                    out[j] = "+";
                }
                else if (arr[j] >= (prev + x - 1) / x) {
                    prev = arr[j] * x;
                    out[j] = "*";
                }
                else {
                    out[j] = "-1";
                    break;
                }
            }
            int count = 0;
            for (int j = 0; j < out.length; j++) {
                if(out[j]==null||out[j].equals("-1")){
                    count++;
                }
            }
            if(count>0){
                System.out.println("-1");
            }else {
                for (int j = 0; j < out.length; j++) {
                    System.out.print(out[j]);
                }
            }
        }
    }
}
