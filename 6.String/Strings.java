// import java.util.Scanner;

public class Strings {

    public static void printLatter(String fullName){
        for(int i = 0; i < fullName.length(); i++){
            System.out.print(fullName.charAt(i) + " ");
        }
    }

    public static void main(String[] args) {
        // char arr[] = {'a', 'b', 'c', 'd'};
        // String str = "abcd";
        // String str1 = new String("abcd");

        // Strings are immutable

        // Scanner sc = new Scanner(System.in);
        // String name; 
        // // name = sc.next(); take just word
        // name = sc.nextLine();
        // System.out.println(name);

        // length function
        // String fullName = "Rimon hossain";
        // System.out.println(fullName.length());

        // String concatenation
        String firstName = "Rimon";
        String lastName = "Hossain";
        String fullName = firstName + " " + lastName;
      ;
        System.out.println(fullName.charAt(0));
        printLatter(fullName);

    }

}
