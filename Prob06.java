package com.ContestProblem;

import java.util.Scanner;

public class Prob06 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        int [][]arr = new int[t][4];

        for (int i = 0; i < t; i++) {
            for (int j = 0; j < 4; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        int []res = new int[t];

        for (int i = 0; i < t; i++) {
            int min = arr[i][0];
            for (int j = 1; j < 4; j++) {
                if(min>arr[i][j]){
                    min = arr[i][j];
                    res[i] = j;
                } else if (min == arr[i][j]) {
                    res[i] = 5;
                }
            }
        }

        for (int i = 0; i < res.length; i++) {
            if(res[i]==0){
                System.out.println("Adarsh");
            } else if (res[i]==1) {
                System.out.println("Nasmiya");
            } else if (res[i]==2) {
                System.out.println("Navneet");
            } else if (res[i]==3) {
                System.out.println("Sachin");
            } else if(res[i]==5){
                System.out.println("Draw");
            }
        }
    }
}
