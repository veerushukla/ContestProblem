package com.ContestProblem;
import java.util.Arrays;
import java.util.Scanner;

public class Prob03 {
    static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();

        if(n>0 && n<=9){
            int []arr = new int[n];
            for (int i = 0; i < n; i++) {
                arr[i] = scan.nextInt();;
            }
            System.out.println(Arrays.toString(arr));
            boolean find = false;

            for (int i = 0; i < arr.length; i++) {
                if(arr[i]==9){
                    find = true;
                    break;
                }
            }

            if (find == false ){
                System.out.println(-1);
            } else {
                int small = arr[0];
                for (int i = 0; i < arr.length; i++) {
                    if(arr[i]<=small){
                        small = arr[i];
                    }
                }
                System.out.println(small);
            }
        }

    }
}
