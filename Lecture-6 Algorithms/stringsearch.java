public class stringsearch {
    public static void main(String[] args) {
        String arr = "krish";
        char target = 'r';
        System.out.println(search(arr, target));
    }

    static int search(String ar,char target){
            if(ar==null){
                return -1;
            }
            for(int i=0;i<ar.length();i++){
                if (target==ar.charAt(i)) {
                    return i;
                }
            }
            return -1;
    }
}
