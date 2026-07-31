public class recursionBasic2 {
    
    public static int tillingProblem(int n) {
        // Base Case 
        if(n==0||n==1) {
            return 1; 
        }

        // Kaam
        // Vertical Choice 

        int fnm1=tillingProblem(n-1);

        // Horizontal Choice 

        int fnm2 = tillingProblem(n-2);

        // Total Ways

        int totalWays = fnm1+fnm2;
        return totalWays;
    }

    // Remove Duplicates in a string

    public static void removeduplicates(String str, int idx, StringBuilder newStr, boolean map[]) {
        
        // Base Case 

        if(idx==str.length()) {
            System.out.println(newStr);
            return;
        }

        // Kaam 

        char currchar = str.charAt(idx);
        if(map[currchar-'a']==true) {
            // Duplicate 
            removeduplicates(str, idx+1, newStr, map);
        } else {
            map[currchar-'a'] = true;
            removeduplicates(str, idx+1, newStr.append(currchar), map);
        }
    }

    // Friends Pairing 

    public static int friendsPairing(int n) {
        // Base Case 

        if(n==1||n==2) {
            return n;
        }

        // Choice - 

        // Single 
        int fnm1 = friendsPairing(n-1);
        // Pair
        int fnm2 = friendsPairing(n-2);
        int pairWays = (n-1)*fnm2;

        // Total Ways 
        int totalWays = fnm1+pairWays;
        return totalWays;

        // Oneline 

        // return friendsPairing(n-1) + (n-1) * friendsPairing(n-2);
    }    

    // Binary Strings Problem 

    public static void printBinaryStrings(int n, int lastPlace, String str) {
        // Base Case 
        if(n==0) {
            System.out.println(str);
            return;
        }

        // Kaam 
        printBinaryStrings(n-1, 0,str+"0");
        if(lastPlace==0) {
            printBinaryStrings(n-1, 1, str+"1");
        }
    }

    public static void main(String[] args) {
       printBinaryStrings(3, 0, "");
    }

}
