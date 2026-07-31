
public class striing {

    public static void printLetters(String str) {
        for(int i=0;i<str.length();i++) {
            System.out.print(str.charAt(i) + " ");
        }
    }
    // Check Palindrome or not 
    public static boolean checkPalindrome(String str) {
        int n = str.length();
        for(int i =0;i<n/2;i++) {
            if (str.charAt(i) != str.charAt(n-i-1)) {
                return false;
            }      
        }
        return true;
    }

    // Shortest distance
    public static float getShortestpath(String path) {
        int x = 0,y=0;
        for (int i = 0; i <path.length() ; i++) {
            char dir = path.charAt(i);
            if(dir=='N') {
                y++;
            } else if (dir == 'S') {
                y--;
            } else if (dir=='E') {
                x++;
            } else {
                x--;
            }
        }
        int X2 = x*x;
        int Y2 = y*y;
        return (float)Math.sqrt(X2+Y2);
    }
    
    // Substring

    public static String subString(String str3, int si, int ei) {
        String substr = "";
        for(int i = si;i<ei;i++) {
            substr +=str3.charAt(i);
        }
        return substr;
    }

    // Print First Letter UpperCase

    public static String toUpperCase(String str) {
        StringBuilder sb = new StringBuilder("");
        
        char ch = Character.toUpperCase(str.charAt(0));
        sb.append(ch);

        for (int i=1;i<str.length();i++) {
            if(str.charAt(i)==' ' && i<str.length()-1) {
                sb.append(str.charAt(i));
                i++;
                sb.append(Character.toUpperCase(str.charAt(i)));
            } else {
                sb.append(str.charAt(i));
            }
        }
        return sb.toString();
    }

    // String Compression (amazon)

    public static String compression(String str) {
        String newStr ="";
        for(int i=0;i<str.length();i++) {
            Integer count =1;
            while(i<str.length()-1 && str.charAt(i) == str.charAt(i+1)) {
                count++;
                i++;
            }
            newStr += str.charAt(i);
            if(count>1) {
                newStr += count.toString();
            }
        }
        return newStr;
    }
    public static void main(String[] args) {

        // Define 

        // char arr[] ={'a','b','c','d'};
        // String str = "abcd";
        // String str2 = new String("Kumaresh");

        // Strings are Immutable 

        //Input

        // Scanner sc = new Scanner(System.in);
        // String FirstName,LastName;
        // System.out.print("Enter Your First Name : ");
        // FirstName = sc.nextLine();
        // System.out.print("Enter Your Last Name : ");
        // LastName = sc.nextLine();

        // Concatenation

        // String fullName = FirstName + " " + LastName;

        // // Output

        // System.out.println(fullName);

        // // Length
        // System.out.println(fullName.length());

        // // charAt method (Searching)

        // System.out.println(fullName.charAt(0));

        // // Print Letter

        // printLetters(str2);
        // String word = "racecar";
        // System.out.println(checkPalindrome(word));

        // Shortest Distance
        // String path = "WNEENESENNN";
        // System.out.println(getShortestpath(path));

        // String function compare
        //s1.equals(s3)

        // Substring
        // String str3 = "Kumaresh";
        // System.out.println(subString(str3, 0, 4));
        // Inbuilt function
        // System.out.println(str3.substring(0, 5));

        // Print Largest String

        // String fruits[] = {"apple", "mango", "banana"};
        // String largest = fruits[0];
        // for(int i=0;i<fruits.length;i++) {
        //     if(largest.compareTo(fruits[i]) < 0) {
        //         largest = fruits[i];
        //     }
        // }
        // System.out.println(largest);

        // String Builder

        // StringBuilder sb = new StringBuilder("");

        // for(char ch='a'; ch<='z'; ch++) {
        //     sb.append(ch);
        // }
        // System.out.println(sb);

        // String str = "hi, i am kumaresh.";
        // System.out.println(toUpperCase(str));

        // String Compression

        String str = "aaabbcccdd";
        System.out.println(compression(str));
    }
}
