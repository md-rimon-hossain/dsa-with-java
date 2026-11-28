// check if a number is odd or even using bit manipulation

public class OddOrEven {
    public static boolean isEven(int number) {
        int bitMask = 1; // 0001 in binary
        return (number & bitMask) == 0;
    }
    public static void main(String[] args){
        int number = 5;
        if (isEven(number)) {
            System.out.println(number + " is even.");
        } else {
            System.out.println(number + " is odd.");
        }
    }
}
