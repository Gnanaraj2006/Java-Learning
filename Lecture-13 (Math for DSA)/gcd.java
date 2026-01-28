public class gcd {
    public static void main(String[] args) {
        System.out.println(gcds(9,18));
    }
    static int gcds(int a,int b){
if (b==0){
    return a;
}
        return a*b/gcds(b,a%b);
    }
}
