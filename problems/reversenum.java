class reversenum {
    public static void main(String[] args) {
        int n = 123;
        int reverse = 0;

        while(n>0){
           int  last_digit = n%10;//3
            n = n/10;//12
            reverse = reverse*10+last_digit;
        }
        System.out.println(reverse);
    }
    
}
