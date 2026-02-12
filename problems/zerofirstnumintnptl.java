public class zerofirstnumintnptl {
    public static void main(String[] args) {
        int a = 00000021323;
        int count = 0;

        while(a>0){
            int rem = a % 10;
             count++;
            a= a / 10;
        }
        System.out.println(count);
    }
}
