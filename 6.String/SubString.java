public class SubString {

    public static String getSubString(String str, int startInx, int endInx){
        String str2 = "";
        for(int i = startInx; i < endInx; i++){
            str2 += str.charAt(i);
        }
        return str2;
    }

    public static void main(String[] args) {
        String str = "Hello world";
        System.out.println(str.substring(0,5)); // built in function
        // System.out.println(getSubString(str,0,5));
    }
        
}
