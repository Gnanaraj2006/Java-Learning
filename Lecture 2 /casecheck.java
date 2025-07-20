import java.util.Scanner;

public class casecheck{
    public static void main(String[] args){

Scanner input = new Scanner(System.in);

char ch = input.next().trim().charAt(0);
//trim is used to reduce the extra spaces 
//char at is used to character in 0 index

if(ch >= 'a' && ch <= 'z'){
    System.out.println("It is a lower case");
}
else{
    System.out.println("It is a upper case");
}




    }
    
}
