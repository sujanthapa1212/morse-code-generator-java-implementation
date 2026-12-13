package com.sujanthapa.morsecode;

import com.sujanthapa.morsecode.Directory.AlphabetCodeDirectory;

import java.util.Scanner;

class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a string you convert in MorseCode: ");
        String str = sc.nextLine();

        for(int i = 0; i < str.length(); i++) {
            if(str.charAt(i) == ' ') {
                System.out.print("/ ");
            }else {
                String code = AlphabetCodeDirectory.alphabetCodeDirectory(str.charAt(i));
                System.out.print(code + " ");
//                System.out.println("");
            }
        }

    }
}
