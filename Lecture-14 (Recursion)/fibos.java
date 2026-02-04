public class fibos {
    public static void main(String[] args) {

        funRev(5);

    }
    static int fib(int n){
        if (n==1 || n==0){
            return 1;
        }

        return fib(n-1)+fib(n-2);
    }
    static void funRev(int n){
if (n==0){
    return;
}
        System.out.println(n);

       funRev(n-1);

    }
}
