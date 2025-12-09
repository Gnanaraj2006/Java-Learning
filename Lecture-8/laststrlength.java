public class laststrlength {
    public static void main(String[] args) {
          String s = "hkrrtbxwkabeihgcdqew";
   String arr = s.trim();
        int freq = 0;
        for(int i = arr.length()-1;i>=0;i--){
            
            if(arr.charAt(i)==' '){
                break;
            }
            
            freq++;
        }
    System.out.println(freq);
    }
}
