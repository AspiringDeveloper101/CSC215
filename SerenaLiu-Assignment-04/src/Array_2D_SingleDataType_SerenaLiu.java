import java.util.Arrays;

/****************************************************************
 *
 * File: Array_2D_SingleDataType_SerenaLiu
 * By: Serena Liu
 * Date: 10/09/2025
 *
 * Description: This program uses two arrays, implemented in 2
 * different methods, to display the alphabet. The program also
 * does not prompt the user for any input.
 *
 ****************************************************************/

public class Array_2D_SingleDataType_SerenaLiu {
    public static void main(String[] args) {
        // Standard 2D array utilizing shorthand notation
        char[][] standardShorthandNotationAlphabets = {
                {'A', ' ', 'B', ' ', 'C', ' ', 'D', ' ', 'E', ' ', 'F', ' ', 'G'},
                {' ', ' ', ' ', ' ', ' ', ' ', 'H', ' ', 'I', ' ', 'J', ' ', 'K'},
                {' ', ' ', ' ', ' ', 'L', ' ', 'M', ' ', 'N', ' ', 'O', ' ', 'P'},
                {' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', 'Q', ' ', 'R', ' ', 'S'},
                {' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', 'T', ' ', 'U', ' ', 'V'},
                {' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', 'W', ' ', 'X'},
                {' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', 'Y', ' ', 'Z'},
        };

        // Irregular 2D ragged/jagged array utilizing multi-step approach
        char[][] jaggedMultistepApproachAlphabets;
        jaggedMultistepApproachAlphabets = new char[7][13];
        jaggedMultistepApproachAlphabets[0][0] = 'A';
        jaggedMultistepApproachAlphabets[0][1] = ' ';
        jaggedMultistepApproachAlphabets[0][2] = 'B';
        jaggedMultistepApproachAlphabets[0][3] = ' ';
        jaggedMultistepApproachAlphabets[0][4] = 'C';
        jaggedMultistepApproachAlphabets[0][5] = ' ';
        jaggedMultistepApproachAlphabets[0][6] = 'D';
        jaggedMultistepApproachAlphabets[0][7] = ' ';
        jaggedMultistepApproachAlphabets[0][8] = 'E';
        jaggedMultistepApproachAlphabets[0][9] = ' ';
        jaggedMultistepApproachAlphabets[0][10] = 'F';
        jaggedMultistepApproachAlphabets[0][11] = ' ';
        jaggedMultistepApproachAlphabets[0][12] = 'G';
        jaggedMultistepApproachAlphabets[1][0] = ' ';
        jaggedMultistepApproachAlphabets[1][1] = ' ';
        jaggedMultistepApproachAlphabets[1][2] = ' ';
        jaggedMultistepApproachAlphabets[1][3] = ' ';
        jaggedMultistepApproachAlphabets[1][4] = ' ';
        jaggedMultistepApproachAlphabets[1][5] = ' ';
        jaggedMultistepApproachAlphabets[1][6] = 'H';
        jaggedMultistepApproachAlphabets[1][7] = ' ';
        jaggedMultistepApproachAlphabets[1][8] = 'I';
        jaggedMultistepApproachAlphabets[1][9] = ' ';
        jaggedMultistepApproachAlphabets[1][10] = 'J';
        jaggedMultistepApproachAlphabets[1][11] = ' ';
        jaggedMultistepApproachAlphabets[1][12] = 'K';
        jaggedMultistepApproachAlphabets[2][0] = ' ';
        jaggedMultistepApproachAlphabets[2][1] = ' ';
        jaggedMultistepApproachAlphabets[2][2] = ' ';
        jaggedMultistepApproachAlphabets[2][3] = ' ';
        jaggedMultistepApproachAlphabets[2][4] = 'L';
        jaggedMultistepApproachAlphabets[2][5] = ' ';
        jaggedMultistepApproachAlphabets[2][6] = 'M';
        jaggedMultistepApproachAlphabets[2][7] = ' ';
        jaggedMultistepApproachAlphabets[2][8] = 'N';
        jaggedMultistepApproachAlphabets[2][9] = ' ';
        jaggedMultistepApproachAlphabets[2][10] = 'O';
        jaggedMultistepApproachAlphabets[2][11] = ' ';
        jaggedMultistepApproachAlphabets[2][12] = 'P';
        jaggedMultistepApproachAlphabets[3][0] = ' ';
        jaggedMultistepApproachAlphabets[3][1] = ' ';
        jaggedMultistepApproachAlphabets[3][2] = ' ';
        jaggedMultistepApproachAlphabets[3][3] = ' ';
        jaggedMultistepApproachAlphabets[3][4] = ' ';
        jaggedMultistepApproachAlphabets[3][5] = ' ';
        jaggedMultistepApproachAlphabets[3][6] = ' ';
        jaggedMultistepApproachAlphabets[3][7] = ' ';
        jaggedMultistepApproachAlphabets[3][8] = 'Q';
        jaggedMultistepApproachAlphabets[3][9] = ' ';
        jaggedMultistepApproachAlphabets[3][10] = 'R';
        jaggedMultistepApproachAlphabets[3][11] = ' ';
        jaggedMultistepApproachAlphabets[3][12] = 'S';
        jaggedMultistepApproachAlphabets[4][0] = ' ';
        jaggedMultistepApproachAlphabets[4][1] = ' ';
        jaggedMultistepApproachAlphabets[4][2] = ' ';
        jaggedMultistepApproachAlphabets[4][3] = ' ';
        jaggedMultistepApproachAlphabets[4][4] = ' ';
        jaggedMultistepApproachAlphabets[4][5] = ' ';
        jaggedMultistepApproachAlphabets[4][6] = ' ';
        jaggedMultistepApproachAlphabets[4][7] = ' ';
        jaggedMultistepApproachAlphabets[4][8] = 'T';
        jaggedMultistepApproachAlphabets[4][9] = ' ';
        jaggedMultistepApproachAlphabets[4][10] = 'U';
        jaggedMultistepApproachAlphabets[4][11] = ' ';
        jaggedMultistepApproachAlphabets[4][12] = 'V';
        jaggedMultistepApproachAlphabets[5][0] = ' ';
        jaggedMultistepApproachAlphabets[5][1] = ' ';
        jaggedMultistepApproachAlphabets[5][2] = ' ';
        jaggedMultistepApproachAlphabets[5][3] = ' ';
        jaggedMultistepApproachAlphabets[5][4] = ' ';
        jaggedMultistepApproachAlphabets[5][5] = ' ';
        jaggedMultistepApproachAlphabets[5][6] = ' ';
        jaggedMultistepApproachAlphabets[5][7] = ' ';
        jaggedMultistepApproachAlphabets[5][8] = ' ';
        jaggedMultistepApproachAlphabets[5][9] = ' ';
        jaggedMultistepApproachAlphabets[5][10] = 'W';
        jaggedMultistepApproachAlphabets[5][11] = ' ';
        jaggedMultistepApproachAlphabets[5][12] = 'X';
        jaggedMultistepApproachAlphabets[6][0] = ' ';
        jaggedMultistepApproachAlphabets[6][1] = ' ';
        jaggedMultistepApproachAlphabets[6][2] = ' ';
        jaggedMultistepApproachAlphabets[6][3] = ' ';
        jaggedMultistepApproachAlphabets[6][4] = ' ';
        jaggedMultistepApproachAlphabets[6][5] = ' ';
        jaggedMultistepApproachAlphabets[6][6] = ' ';
        jaggedMultistepApproachAlphabets[6][7] = ' ';
        jaggedMultistepApproachAlphabets[6][8] = ' ';
        jaggedMultistepApproachAlphabets[6][9] = ' ';
        jaggedMultistepApproachAlphabets[6][10] = 'Y';
        jaggedMultistepApproachAlphabets[6][11] = ' ';
        jaggedMultistepApproachAlphabets[6][12] = 'Z';

        System.out.println("Displaying contents in any 2D arrays: ");
        displayArrays(standardShorthandNotationAlphabets);
        System.out.println("Displaying contents in any 2D arrays: ");
        displayArrays(jaggedMultistepApproachAlphabets);

    }

    // Method to display 2D array
    public static void displayArrays(char[][] arrays) {
        for (int row = 0; row < arrays.length; row++) {
            for (int col = 0; col < arrays[row].length; col++) {
                System.out.print(arrays[row][col] + " ");
            }
            System.out.println();
        }
    }
}
