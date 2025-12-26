public class fbs {

    public static void main(String[] args) {
        int ans = fibo(5);
        System.out.println(ans);
    }

    static int fibo(int n ){
        if(n == 0 || n == 1){
            return n;
        }



        return fibo(n-2)+fibo(n-1); }
}
