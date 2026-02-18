public class fiboseries {
    public static void main(String[] args){

        int n = 5;
        fibo(n);


    }


    static void fibo(int n){

        int a = 0;
        int b = 1;
        System.out.println(a);
        for (int i = 2; i <=n; i++) {
            int temp = b;
            b = b + a;
            a = temp;
            System.out.println(b);

        }
          }
}
