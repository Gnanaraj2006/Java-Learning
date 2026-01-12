public class primenumber {
    public static void main(String[] args) {
        int n = 11;

        for (int i = 2; i < n;i++){
            if (n%i==0){
                System.out.println("not a prime");
            }
            else {
                System.out.println("prime");
            }
        }
    }
}
