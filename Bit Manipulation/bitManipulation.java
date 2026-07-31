public class bitManipulation {
    // Check Odd or Even
    public static void oddOrEven(int number) {
        int bitmask = 1;
        if((number & bitmask) == 0) {
            System.out.println("The given number is Even");
        } else {
            System.out.println("The given number is Odd ");
        }
    }

    // Get ith Bit
    public static int getithBit(int number, int i) {
        int bitmask = 1<<i;
        if((number&bitmask)==0) {
            return 0;
        } else {
            return 1;
        }
    }

    // Set ith Bit
    public static int setithBit(int number, int i) {
        int bitmask = 1<<i;
        return number|bitmask;
    }

    // Clear ith Bit
    public static int clearithBit(int number, int i) {
        int bitmask = ~(1<<i);
        return number&bitmask;
    }

    //Update ith Bit
    public static int updateithBit(int number, int i, int newBit) {
        if(newBit == 0) {
            return clearithBit(number, i);
        } else {
            return setithBit(number, i);
        }

        // number = clearithBit(number, i);
        // int BitMask = newBit<<i;
        // return n| BitMask;
    }

    // Clear last ith Bit 
    public static int clearLastithBit(int number, int i) {
        int BitMask = ((~0)<<i);
        return number & BitMask;
    }

    // Clear Range of Bits 
    public static int clearRangeofBits(int number, int i, int j) {
        int a = (~0)<<(j+1);
        int b = (1<<i)-1;
        int BitMask = a|b;
        return number&BitMask;
    }

    // Power of 2 or not 
    public static boolean isPowerofTwo(int number) {
        // if((number&(number-1))==0) {
        //     return true;
        // } else {
        //     return false;
        // }

        return (number&(number-1))==0;
    }

    // Count set bits
    public static int countSetBits(int number) {
        int count =0;
        while(number>0) {
            if((number&1) != 0) {
                count++;
            }
            number=number>>1;
        }
        return count;
    }

    // Fast Exeponentiation 
    public static int fastExponentiation(int a, int number) {
        int ans = 1;

        while(a>0) {
            if((number&1) !=0) {
                ans = ans*a;
            }
            a = a*a;
            number = number>>1;
        }
        return ans;
    }
    public static void main(String[] args) {
        System.out.println(fastExponentiation(3, 5));
    }
}
