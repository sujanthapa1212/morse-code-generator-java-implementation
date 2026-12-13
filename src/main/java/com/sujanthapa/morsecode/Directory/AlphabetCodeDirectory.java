package com.sujanthapa.morsecode.Directory;

public class AlphabetCodeDirectory {

    public static String alphabetCodeDirectory(char alphabet) {

        return switch (Character.toLowerCase(alphabet)) {
            case 'a' -> "._";
            case 'b' -> "-...";
            case 'c' -> "-.-.";
            case 'd' -> "-..";
            case 'e' -> ".";
            case 'f' -> "..-.";
            case 'g' -> "--.";
            case 'h' -> "....";
            case 'i' -> "..";
            case 'j' -> ".---";
            case 'k' -> "-.-";
            case 'l' -> ".-..";
            case 'm' -> "--";
            case 'n' -> "-.";
            case 'o' -> "---";
            case 'p' -> ".--.";
            case 'q' -> "--.-";
            case 'r' -> ".-.";
            case 's' -> "...";
            case 't' -> "-";
            case 'u' -> "..-";
            case 'v' -> "...-";
            case 'w' -> ".--";
            case 'x' -> "-..-";
            case 'y' -> "-.--";
            case 'z' -> "--..";
            default -> "Invalid alphabet";
        };
    }
}
