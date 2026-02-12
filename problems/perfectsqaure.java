public class perfectsqaure {
    static void main(String[] args) {


        System.out.println(isPerfectSquare(1));

    }
    public static boolean isPerfectSquare(int num) {

        for(int i=0; i<= num/2;i++){
            if(num==i*i){
                return true;
            }
        }
        return false;}
}
