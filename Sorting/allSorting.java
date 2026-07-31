public class allSorting {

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

// Quick Sort

public class quickSortCode {
    public static void printArr(int arr[]) {
        for(int i=0;i<arr.length; i++) {
            System.out.print(arr[i]);
        }
        System.out.println();
    }

    public static void quickSort(int arr[], int si, int ei) {
        if(si>=ei) {
            return;
        }

        // last element 
        int pIdx = partition(arr, si, ei);
        quickSort(arr, si, pIdx-1);
        quickSort(arr, pIdx+1, ei);

    }

    public static int partition(int arr[], int si, int ei) {
        int pivot = arr[ei];
        int i = si-1; // to make place smaller than pivot

        for(int j=si;j<ei;j++) {
            if(arr[j]<=pivot) {
                i++;
                // Swap
                int temp = arr[j];
                arr[j] = arr[i];
                arr[i] = temp;
            }
        }
        i++;
        int temp = pivot;
        arr[ei] = arr[i];
        arr[i] = temp;

        return i;
    }

    public static void main(String[] args) {
        int arr[] = {6,3,9,5,2,8};
        quickSort(arr, 0, arr.length-1);
        printArr(arr);
    }
}

// Merge Sort

public class divideConquer {
    public static void printArr(int arr[]) {
        for(int i=0;i<arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void mergeSort(int arr[],int si, int ei) {
        if(si>=ei) {
            return;     // Base Case 
        }

        int mid = si+(ei-si)/2;
        mergeSort(arr, si, mid);    // Left part 
        mergeSort(arr, mid+1, ei);  // Right part

        merge(arr,si,mid,ei);
    }

    public static void merge(int arr[], int si, int mid , int ei ) {
        int temp [] = new int[ei-si+1];
        int i = si;    // Iterator for left part
        int j = mid+1; // Iterator for Right part
        int k =0;      // Iterator for temp arr

        while(i<=mid && j<= ei) {
            if(arr[i]<arr[j]) {
                temp[k] = arr[i];
                i++;
            } else {
                temp[k] = arr[j];
                j++;
            }
            k++;
        }
        // Left part
        while(i<=mid) {
            temp[k++] = arr[i++];
        }
        // Right part 
        while(j<=ei) {
            temp[k++] = arr[j++];
        }

        // Copy temp to original arr
        for(k=0,i=si;k<temp.length;k++,i++) {
            arr[i] = temp[k];
        }
    }

    public static void main(String[] args) {
        int arr[] = {6,3,9,5,2,8};
        mergeSort(arr, 0, arr.length-1);
        printArr(arr);
    }
}
