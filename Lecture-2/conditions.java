public class conditions {

    public static void main(String[] args) {
        //Lets begin if else statements
    //lets check if the salary is above 10000 we can print that value or else value
    int salary = 25000;
    // 
    if(salary>10000){
        salary+=1000;
    }
    else if(salary<20000){
        salary+=8000;
    }
    else{
        salary-=20000;
    }
    System.out.println(salary);


    
    }
}