public class Sorting {

    // Bubble Sort
      
    public static void bubbleSort(int arr[]) {
        for(int i=0;i<arr.length-1;i++) {
            int swapNo = 0;
            for(int j=0;j<arr.length-1-i;j++){
                if(arr[j]>arr[j+1]) {
                    int temp = arr[j+1];
                    arr[j+1] = arr[j];
                    arr[j] = temp;
                    swapNo++;
                }
            }
            if(swapNo==0) {
                System.out.println("Given array is already sorted no need to change");
                break;
            }
        }
    }

    // Selection Sort

    public static void selectionSort(int arr[]) {
        for(int i = 0; i<arr.length-1;i++) {
            int minPos =i;
            for(int j=i+1; j<arr.length; j++) {
                if(arr[j]<arr[minPos]) {
                    minPos = j;
                }
            }
            //Swap 
            int temp = arr[minPos];
            arr[minPos] = arr[i];
            arr[i] = temp;
        }
    }

    // Insertion Sort

    public static void insertionSort (int arr[]) {
        for(int i =1; i<arr.length;i++) {
            int curr = arr[i];
            int prev = i-1;
            while(prev>=0 && arr[prev]>curr) {
                arr[prev+1] = arr[prev];
                prev--;
            }
            // Insertion
            arr[prev+1] = curr;
        }
    }

    // Counting Sort

    public static void countingSort(int arr[]) {
        int largest = Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++) {
            largest = Math.max(largest, arr[i]);
        }

        int count[] = new int[largest+1];
        for(int i=0;i<arr.length;i++) {
            count[arr[i]]++;
        }

        // Sorting
        int j =0;
        for(int i=0;i<count.length;i++) {
            while(count[i]>0) {
                arr[j]=i;
                j++;
                count[i]--;
            }
        }
    }

    // Print Array 

    public static void printArr(int arr[]) {
        for(int i=0;i<arr.length;i++) {
            System.out.print(arr[i] + " ");
        }
    }


    public static void main(String args[]) {
        int arr[] ={5,4,1,3,2};
        insertionSort(arr);
        printArr(arr);
    }
}

