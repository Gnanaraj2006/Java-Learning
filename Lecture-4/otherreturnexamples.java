public class otherreturnexamples {
    public static void main(String[] args){
        String personalized = mygreet(" Krishna");
        System.out.println(personalized);

    swap(23, 12);  
}
    static String mygreet(String name) {
       String message = "Hello"+ name;
       return message;
    }

    //JAVA is a pass by value not a pass by reference
    
    static void swap(int a , int b){//In Java function only called as method in Java...
       int temp = a;
       a = b;
       b = temp;
       System.out.println("Swapped values are = "+a+" "+b);  
    }
    

}
