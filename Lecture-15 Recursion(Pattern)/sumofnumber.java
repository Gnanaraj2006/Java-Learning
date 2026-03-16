public class sumofnumber {

    public static void main(String[] args) {
        System.out.println(sum(123));
    }
    static int sum(int n){

if (n==0){
    return n;
}

        return n%10 + sum(n/10);
    }
}
