public class stringsearch {
    public static void main(String[] args) {
        String arr = "krish";
        char target = 'r';
        System.out.println(search(arr, target));
        

    }

    static boolean search(String ar,char target){
            if(ar==null){
                return false;
            }
            for(int i=0;i<ar.length();i++){
                if (target==ar.charAt(i)) {
                    return true;
                }
            }
            return false;
    }
}
