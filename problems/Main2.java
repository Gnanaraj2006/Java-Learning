public class Main2{
    public static void main(String[] args){
        int prev = 0;
        int curr = 1;
        int n = 5;
        for(int i = 1;i<n;i++){
            int next = prev + curr;
            prev = curr;
            curr = next;
        }
        System.out.println(curr);
    }
}

