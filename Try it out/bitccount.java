public class bitccount {
    public static void main(String[] args) {
        


        int n = 10;
        int chck =0;
        int count = 0;
        boolean isvalid= true;
        while (n > 0) {
            
            int rem = n%2;
         
            if(rem!=chck){
                chck = 1;
                count++;
            }
            if (count >1) {
                isvalid = false;
                break;
            }
               n=n/2;
        }
       if (isvalid) {
        System.out.println("True");
       }
       else{
        System.out.println(false);
       }
    }
}
