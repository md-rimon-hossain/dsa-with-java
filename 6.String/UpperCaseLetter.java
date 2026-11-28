public class UpperCaseLetter {  // O(n) time complexity

    public static String convertToUpperCase(String str) {
        StringBuilder upperCaseStr = new StringBuilder();

        char ch = Character.toUpperCase(str.charAt(0));
        upperCaseStr.append(ch);

        for (int i = 1; i < str.length(); i++) {
            if (str.charAt(i) == ' ' && i < str.length() - 1) {
                upperCaseStr.append(str.charAt(i));
                i++;
                upperCaseStr.append(Character.toUpperCase(str.charAt(i)));
            } else {
                upperCaseStr.append(str.charAt(i));
            }
        }
        return upperCaseStr.toString();
    }

    public static void main(String[] args) {
        String str = "hello, i am rimon hossain. ";
        String upperCaseStr = convertToUpperCase(str);
        System.out.println(upperCaseStr);
    }
}
