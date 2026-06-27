public class stringrever {
    public static void main(String[] args) {


    String a = "";
    String b = "krish";

    for(int i=0; i<b.length();i++){

        a = a+ b.charAt(b.length() - 1 -i);
    }

        System.out.println(a);
    }

}
