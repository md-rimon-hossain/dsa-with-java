class Operation {
    public static int getIthBit(int n, int i) {
        int bitMask = 1 << i;
        if ((n & bitMask) == 0) {
            return 0;
        } else {
            return 1;
        }
    }

    public static int setIthBit(int n, int i) {
        int bitMask = 1 << i;

        return n | bitMask;
    }

    public static int clearIthBit(int n, int i) {
        int bitMask = 1 << i;

        return n & (~bitMask);
    }

    public static int updateIthBit(int n, int i, int newBit) {

        // approach 1
        // if (newBit == 0) {
        // return clearIthBit(n, i);
        // } else {
        // return setIthBit(n, i);
        // }

        // approach 2
        // Clear the ith bit
        n = clearIthBit(n, i);
        int bitMask = newBit << i;

        return n | bitMask;
    }

    public static int clearLastIBits(int n, int i) {
        int bitMask = (~0) << i;

        return n & bitMask;
    }

    public static int clearRangeOfBits(int n, int i, int j) {
        int a = (~0) << (j + 1);
        int b = (1 << i) - 1;
        int bitMask = a | b;

        return n & bitMask;
    }

    public static boolean isPowerOfTwo(int n) {
        return (n & (n - 1)) == 0 ? true : false;
    }

    public static void main(String[] args) {
        // System.out.println(getIthBit(5, 2));
        // System.out.println(clearIthBit(10, 1));
        // System.out.println(clearRangeOfBits(10, 2, 4));
        System.out.println(isPowerOfTwo(16));
    }
}
