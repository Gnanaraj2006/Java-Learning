import java.util.Arrays;

public class VarArgs {//Variable arguements length is not constant it varies
    public static void main(String[] args) {
        fun(2,3,4,5,67,74,4214,123,123,341);
        
    }
    static void fun(int...v){
        System.out.println(Arrays.toString(v));
    }
}