public class ownlogicprime {
    public static void main(String[] args) {
   
    // Scanner in = new Scanner(System.in);
    // int n = in.nextInt();
    // boolean ans = isprime(n);  
    // System.out.println(ans);  
   
    
    for(int i=0;i<=1000;i++){
           if (isprime(i)) {
            System.out.println(i);
           }
            
        }
    }
    static boolean isprime(int n){

        if (n<=1) {
            return false;            
        }
        int c = 2;
        while (c*c <=n) {
            if (n%c==0) {
                
                return false;     
                
               
            }
           
             c++;  
        }
        return true;


    
}}

