public class overloading {
    public static void main(String[] args) {
        fun(80);
        fun("krish");
    }
    static void fun(int a){
        System.out.println(a);

    }
    static void fun(String a){
        System.out.println(a);
    }
}
