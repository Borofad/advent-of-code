package aoc.y2015;

import aoc.util.Input;

import java.util.List;

public class Day11 {
    public static void main(String[] args) {
        List<String> input = Input.lines(2015, 11);

        System.out.println(nextValidPassword(input.get(0)));
        System.out.println(nextValidPassword(nextValidPassword(input.get(0))));
    }

    private static String nextValidPassword(String curr) {
        char[] currArr = curr.toCharArray();
        do {
            for (int i = currArr.length - 1; i >= 0; i--) {
                if (currArr[i] == 'z') {
                    currArr[i] = 'a';
                } else {
                    currArr[i]++;
                    break;
                }
            }
        } while (!isValidPassword(currArr));

        return new String(currArr);
    }

    private static boolean isValidPassword(char[] arr) {
        boolean hasIncreasingTriplet = false;
        int pairCount = 0;
        int sameCharsInARow = 1;
        boolean containsBadChars = false;
        for (int i = 0; i < arr.length; i++) {
            if (i >= 2 && arr[i - 2] + 1 == arr[i - 1] && arr[i - 1] + 1 == arr[i]) {
                hasIncreasingTriplet = true;
            }

            if (i >= 1 && arr[i - 1] == arr[i] && sameCharsInARow % 2 != 0) {
                pairCount++;
                sameCharsInARow++;
            } else {
                sameCharsInARow = 1;
            }

            if (arr[i] == 'i' || arr[i] == 'o' || arr[i] == 'l') {
                containsBadChars = true;
            }
        }

        return hasIncreasingTriplet && pairCount >= 2 && !containsBadChars;
    }
}
