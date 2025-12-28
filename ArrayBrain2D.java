import java.util.Scanner;
public class ArrayBrain2D {
    public static void main(String[] args) {
    Scanner scn = new Scanner(System.in);
    System.out.print("Enter number of rows: ");
    int rows = scn.nextInt();
    System.out.print("Enter number of columns: ");
    int m = scn.nextInt();
    int[][] array = new int[rows][m];
    System.out.println("Enter elements of the array:");
    for(int i = 0; i < rows; i++) {
        for(int j = 0; j < m; j++) {
            array[i][j] = scn.nextInt();
        }
    }

    System.out.println("The entered 2D array is:");
    for(int i = 0; i < rows; i++) {
        for(int j = 0; j < m; j++) {
            System.out.print(array[i][j] + " ");
        }
        System.out.println();
    }

    scn.close();
    }

}