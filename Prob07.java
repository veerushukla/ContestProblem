package com.ContestProblem;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Scanner;

public class Prob07 {
    static void main(String[] args) {
        //normal way
//        Scanner sc = new Scanner(System.in);
//        int n = sc.nextInt();
//        String []name = new String[n];
//        int count;
//        for (int i = 0; i < n; i++) {
//            name[i] = sc.next();
//            count = 0;
//            for (int j = 0; j < i; j++) {
//                if(name[i].equals(name[j])){
//                    count++;
//                    break;
//                }
//            }
//            if (count>0){
//                System.out.println("yes");
//            }else {
//                System.out.println("no");
//            }
//        }

//        System.out.println(Arrays.toString(name));

        //hashset way
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        HashSet<String> set = new HashSet<>();

        for (int i = 0; i < n; i++) {
            String name = sc.next();

            if(set.contains(name)){
                System.out.println("yes");
            }else {
                System.out.println("no");
                set.add(name);
            }
        }

    }
}
