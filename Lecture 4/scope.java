public class scope {
    public static void main(String[] args) {
        int a = 10;
        int b = 20;
        scope(a);
        
        {
        //    int a=90; a is initialized out the funtion we cannot intiliaze a again
        //but we can change the value of the a
        a = 100;
        System.out.println(a);

        for(int i=0;i<4;i++){
            System.out.println(i);
        }
        }
    }
    static void scope(int a){
        a = 30;
        System.out.println(a); //a cannot be accesed by outside of the main func that is called as scope
    }
}
//scoping rules
//we cannot initilize the same variable outside the main function
//but we can use it or modify the value of the variable
//{ }new block elements cannot be used outside 
//but it can be initilaized again in a same variable that exist in block