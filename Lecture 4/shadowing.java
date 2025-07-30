public class shadowing {
    static int x = 90;//This will be shadowed at the line 4 and 10
    public static void main(String[] args) {
        System.out.println(x);
        int x = 100;//This will be shadowed at the line 6
        System.out.println(x);
        fun();
    }
    static void fun(){
        System.out.println(x);
    }
    
}
