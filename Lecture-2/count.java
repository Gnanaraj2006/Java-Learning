public class count {
 public static void main(String[] args) {
    /*namaku theva first ennanu paathom na...45535 indhe digits la ethana 5 irukunu pakkaporom
    so namma adhuku enna panalam na namaku therunche 2 formula
    n n % 10 reminder last value vaa irukum adhu if( 5 == anu paapom)
    then adhu illlanaa last value ve thukiralam la crct ah so adhuku
    n= n / 10 last value ve thukirum idhu simple 
     */
    int n = 35556465;
    int count = 0;
while (n>=0) {
    int rem = n % 10;

    if (rem == 5) {
        count++;
    }
n = n / 10;
    
}
System.out.println(count);
    

        
}}

 
    

