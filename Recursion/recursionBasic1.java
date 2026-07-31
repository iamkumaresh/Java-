
public class recursionBasic1 {

    // Print numbers from n to 1 (Decreasing Order)

    public static void printNto1(int n) {
        if(n==1) {
            System.out.println(n);
            return;
        }
        System.out.print(n + " ");
        printNto1(n-1); 
    }

    // Print numbers from 1 to n (Increasing Order)

    public static void print1toN(int n) {
        if(n==1) {
            System.out.print(n + " ");
            return;
        }
        print1toN(n-1);
        System.out.print(n + " ");
    }

    // Print Factorial of a number

    public static int calcFact(int n ) {
        if(n==0) {
            return 1;
        }
        int factNm1 = calcFact(n-1);
        int factN = n*factNm1;
        return factN;
    }

    // Print Sum of first n natural numbers

    public static int sumOfFnNum(int n ) {
        if(n==1) {
            return 1;
        }
        int sumNm1 = sumOfFnNum(n-1);
        int sumN = n+sumNm1;
        return sumN;
    }

    // Print Nth Fibonacci Number 

    public static int fibonacci(int n) {
        if(n==0 || n==1) {
            return n;
        } 
        int fibNm1 = fibonacci(n-1);
        int fibNm2 = fibonacci(n-2);
        int fibN = fibNm1+fibNm2;
        return fibN;
    }

    // Check if a given array is sorted or not 

    public static boolean isShorted(int arr[],int i) {
        if(i==arr.length-1) {
            return true;
        }
        if(arr[i]>arr[i+1]) {
            return false;
        } 

        return isShorted(arr, i+1);
    }

    // WAF to find the first occurence of an element in an array

    public static int firstOccurence(int arr[],int key, int i) {
        if(arr[i]==key) {
            return i;
        } else if(i==arr.length-1) {
            return -1;
        }
        return firstOccurence(arr, key, i+1);
    }

    // WAF to find the last occurence of an element in an array

    public static int lastOccurence(int arr[],int key, int i) {
        if(i== arr.length) {
            return -1;
        }
        int isFound = lastOccurence(arr, key, i+1);
        if(isFound == -1 && arr[i] == key) {
            return i;
        } 

        return isFound;
    }

    // Print x to the power n

    public static int calcXpowN(int x, int n) {
        if(n==0) {
            return 1;
        }
        int xpowNm1 = calcXpowN(x, n-1);
        int xpowN = x*xpowNm1;
        return xpowN;
    }

    // Optimized

    public static int optimizedPower(int x, int n) {
        if(n==0) {
            return 1;
        }
        int halfPower = optimizedPower(x, n/2);
        int halfPowSq = halfPower * halfPower;

        // if number is odd
        if(n%2!=0) {
            halfPowSq = x*halfPowSq;
        }

        return halfPowSq;
        
    }

    public static void main(String[] args) {
        System.out.println("C O D I N G");
    }
}
