import java.util.ArrayList;

public class arrayList {

    public static void swap(ArrayList<Integer>list, int indx1, int indx2) {
        int temp = list.get(1);
        list.set(indx1, list.get(indx2));
        list.set(indx2, temp);
    }

    // Container With Most Water (Brute Force)  O(n^2)
    public static int storeWater(ArrayList<Integer> height) {
        int maxWater = 0;

        for(int i=0; i<height.size();i++) {
            for(int j=i+1; j<height.size(); j++) {
                int ht = Math.min(height.get(i), height.get(j));
                int width = j-i;
                int currWater = ht*width;
                maxWater = Math.max(maxWater, currWater);
            }
        }
        return maxWater;
    }

    // 2 Pointer Approach       O(n)

    public static int storeWaterPA(ArrayList<Integer> height) {
        int maxWater = 0;
        int lp = 0, rp = height.size()-1;
        
        while(lp<rp) {
            int ht = Math.min(height.get(lp), height.get(rp));
            int width = rp-lp;
            int currWater = ht*width;
            maxWater = Math.max(maxWater, currWater);

            if(height.get(lp)<height.get(rp)) {
                lp++;
            } else {
                rp--;
            }
        }
        return maxWater;
    }

    // Pair Sum pointer Approach 

    public static boolean pairSum(ArrayList<Integer> list, int target) {
        int lp = 0, rp = list.size()-1;
        while (lp<rp) {
            if((list.get(lp)+list.get(rp))==target) {
                return true;
            } else if((list.get(lp)+list.get(rp))<target) {
                lp++;
            } else {
                rp--;
            }
        }
        return false;
    }

    // Pair Sum2 Pointer Approach

    public static boolean pairSum2(ArrayList<Integer>list, int target) {
        int bp = -1, n = list.size();
        for(int i=0; i<list.size(); i++) {
            if(list.get(i)>list.get(i+1)) {     // Breaking point
                bp =i;
                break;
            }
        }

        int lp = bp+1;
        int rp = bp;

        while(lp != rp) {
            // Case 1:
            if((list.get(lp)+ list.get(rp)) == target) {
                return true;
            } else if ((list.get(lp)+ list.get(rp)) < target) {
                lp = (lp+1) % n;        // Case 2
            } else {
                rp = (n+rp-1) % n;      // Case 3
            }
        }
        return false;
    }

    public static void main(String[] args) {
        // ArrayList<Integer>list = new ArrayList<>(); 

        // // 1. Add Element O(1)
        // list.add(2);
        // list.add(5);
        // list.add(9);
        // list.add(6);
        // list.add(8);
        
        // list.add(1,9);  // O(n)

        // System.out.println(list);

        // // 2. Get Element  O(1)
        // System.out.println(list.get(2));

        // // 3. Remove Element  O(n)
        // list.remove(2);
        // System.out.println(list);

        // // 4. Set Element at Index  O(n)
        // list.set(2, 10);

        // System.out.println(list);

        // // 5. Contains Element (Exist on the ArrayList or not)  O(n)
        // System.out.println(list.contains(1));
        // System.out.println(list.contains(11));

        // // Print ArrayList
        // System.out.println(list.size());
        // for(int i=0; i<list.size(); i++) {
        //     System.out.print(list.get(i));
        // }
        // System.out.println();

        // // Print Reverse ArrayList O(n)

        // for(int i =list.size()-1;i>=0;i--) {
        //     System.out.print(list.get(i));
        // }
        // System.out.println();

        // // Find MAximum in an ArrayList
        // int max = Integer.MIN_VALUE;
        // for(int i=0; i<list.size();i++) {
        //     if(list.get(i)>max) {
        //         max=list.get(i);
        //     }
        // }
        // System.out.println("Maximum number is : "+max);

        // int indx1 =1, indx2 =3;
        // System.out.println(list);
        // swap(list, indx1, indx2);
        // System.out.println(list);


        // Sorting 

        // System.out.println("Before Sorting :" + list);
        // Collections.sort(list); // Assending Order
        // System.out.println("Assending Order Sorting :" + list);
        // Collections.sort(list, Collections.reverseOrder()); // Descending Order
        // System.out.println("Decending Order Sorting :" + list);

        // Multi Dimensional Array List

        // ArrayList<ArrayList<Integer>>mainList = new ArrayList<>();
        // ArrayList<Integer>list = new ArrayList<>();
        // list.add(1); list.add(2);
        // mainList.add(list);
        // ArrayList<Integer>list2 = new ArrayList<>();
        // list2.add(3); list2.add(4);
        // mainList.add(list2);

        // // Print 

        // for(int i=0;i<mainList.size();i++) {
        //     ArrayList<Integer> currList = mainList.get(i);
        //     for(int j=0;j<currList.size();j++) {
        //         System.out.print(currList.get(j) + " ");
        //     }
        //     System.out.println();
        // }

        // Container With Most Water (Brute Force)

        // ArrayList<Integer>height = new ArrayList<>();
        // // 1,8,6,2,5,4,8,3,7
        // height.add(1);
        // height.add(8);
        // height.add(6);
        // height.add(2);
        // height.add(5);
        // height.add(4);
        // height.add(8);
        // height.add(3);
        // height.add(7);

        // System.out.println(storeWaterPA(height));
        

        // Pair Sum -   1

        // ArrayList<Integer> list = new ArrayList<>();
        // for(int i = 1; i<=6; i++) {
        //     list.add(i);
        // }
        // System.out.println(list);
        // int target =50;
        
        // // // Brute Force 
        // // for(int i=0; i<list.size();i++) {
        // //     for(int j=i+1; j<list.size(); j++) {
        // //         if((list.get(i)+list.get(j))==5) {
        // //             System.out.println("Pair : " + list.get(i) + "," + list.get(j));
        // //         }
        // //     }
        // // }

        // System.out.println(pairSum(list, target));


        //  Pair Sum - 2  (Pointer Approach)

        ArrayList<Integer> list5 = new ArrayList<>();
        list5.add(11);
        list5.add(15);
        list5.add(6);
        list5.add(8);
        list5.add(9);
        list5.add(10);

        int target = 16;

        System.out.println(pairSum2(list5, target));
    }
}
