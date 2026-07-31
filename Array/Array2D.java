
import java.util.Scanner;

public class Array2D {
    public static void input2DArray(int matrix[][], int m, int n) {
        Scanner sc = new Scanner(System.in);
        for(int i =0; i<m;i++) {
            for(int j=0;j<n;j++) {
                System.out.print("Enter number (" + i + "," + j + ") : ");
                matrix[i] [j] = sc.nextInt();
            }
        }
    }
    public static void print2DArray(int matrix[][],int m , int n) {
        System.out.println("2D Array is : ");
        for(int i=0;i<m;i++) {
            for(int j=0;j<n;j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }
    public static boolean search(int matrix[][],int m, int n,int key) {
        for(int i =0;i<m;i++) {
            for(int j=0;j<n;j++) {
                if(key==matrix[i][j]) {
                    System.out.println("Found at cell : (" + i + "," + j + ")" );
                    return true;
                }
            }
        }
        System.out.println("Key not found ");
        return false;
    }
    public static void printSpiral(int matrix[][],int m,int n) {
        int startRow =0;
        int endRow = m-1;
        int startCol = 0;
        int endCol = n-1;

        while(startRow <= endRow && startCol<=endCol) {
            // top boundary 
            for(int j=startCol;j<endCol;j++) {
                System.out.print(matrix[startRow][j] + " ");
            }
            // right
            for(int i=startRow+1;i<endRow;i++) {
                System.out.print(matrix[i][endCol] + " ");
            }
            //bottom
            for(int j=endCol-1;j>=startCol;j--) {
                if(startRow==endRow) {
                    break;
                }
                System.out.print(matrix[endRow][j] + " ");
            }
            // left
            for(int i=endRow-1;i>=startRow+1;i--) {
                if(startCol==endCol) {
                    break;
                }
                System.out.print(matrix[i][startCol] + " ");
            }
            startCol++;
            startRow++;
            endCol--;
            endRow--;
        }
        System.out.println();
    }
    public static int diagonalSum(int matrix[][]) {
        int sum = 0;
        // for(int i=0;i<matrix.length;i++) {
        //     for(int j=0;j<matrix[0].length;j++) {
        //         if(i==j) {
        //             sum +=matrix[i][j];
        //         }else if(i+j==matrix.length-1) {
        //             sum+=matrix[i][j];
        //         }
        //     }
        // }
        for(int i=0;i<matrix.length;i++) {
            //PD
            sum += matrix[i][i];
            //sd
            if(i!=matrix.length-1-i) {
                sum += matrix[i][matrix.length-i-1];
            } 
        }
        return sum;
    }
    public static boolean searchinSortedMatrix(int matrix[][], int key) {
        int row = 0, col = matrix[0].length-1;

        while(row<matrix.length && col>=0) {
            if(matrix[row][col]==key) {
                System.out.println("Found key at (" + row + ","+col +")");
                return true;
            } else if (key< matrix[row][col]) {
                col--;
            } else {
                row++;
            }
        }
        System.out.println("Key not found! ");
        return false;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of row : ");
        int m = sc.nextInt();
        System.out.print("Enter number of column : ");
        int n = sc.nextInt();
        int matrix[] [] = new int [m] [n];
        input2DArray(matrix, m, n);
        print2DArray(matrix, m, n);
        int key =33;
        // System.out.print("Enter a number to find : ");
        // int key = sc.nextInt();
        // search(matrix, m, n, key);
        // printSpiral(matrix, m, n);
        // System.out.println(diagonalSum(matrix));
        searchinSortedMatrix(matrix, key);
    }
}
