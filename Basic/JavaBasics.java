
import java.util.Scanner;

public class JavaBasics {
    public static int searchinArr(int array[][], int key) {
        int keyCount =0;
        for(int i=0;i<array.length;i++) {
            for(int j =0;j<array[0].length;j++) {
                if(array[i][j]==key) {
                    keyCount++;
                }
            }
        }
        return keyCount;
    }
    public static int sumArr(int arr2[][],int row) {
        int sum =0;
        for(int i=0;i<arr2.length;i++) {
            sum += arr2[row-1][i];
        }
        return sum;
    }

    public static void transpose(int arr[][]) {
        int row = arr.length;
        int col = arr[0].length;
        int transpose[][] = new int [col][row];
        System.out.println("Before Transpose");
        printArr(arr);
        for(int i=0;i<row;i++) {
            for(int j=0;j<col;j++) {
                transpose[j][i] = arr[i][j];
            }      
        }
        printArr(transpose);
        
    }

    public static void printArr(int arr[][]) {
        for(int i=0;i<arr.length;i++) {
            for(int j=0;j<arr[0].length;j++) {
                System.out.print(arr[i][j] + " ");
            }  
            System.out.println();      
        }
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int array[][] = {{4,7,8},{8,8,7}};
        int arr2[][] = {{1,4,9},{11,4,3},{2,2,3}};
        int key = 7;
        // System.out.println(searchinArr(array, key));
        // System.out.print("Enter Row number : ");
        // int row = sc.nextInt();
        // System.out.println(sumArr(arr2, row));
        transpose(array);
    }
}