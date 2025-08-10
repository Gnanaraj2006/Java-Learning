import java.util.Scanner;

public class switchstatement {
    public static void main(String[] nkljn){

try (Scanner in = new Scanner(System.in)) {
    String fruit = in.next();
    
    
    // switch (fruit) {
    //     case "Apple":
    //         System.out.println("The sweet red fruit");
    //         break;
    //     case "Mango":
    //         System.out.println("the king of the fruit");
    //         break;
    //     case "pineapple":
    //         System.out.println("The yello color nice fruit");
    //         break;
    //     case "guava":
    //         System.out.println("the inner layer pink fruit");
    //         break;
    //     default:
    //         System.out.println("i think grapes are better");
    //         break;
            
    // }
    
    switch (fruit) {
        case "Mango" -> System.out.println("King of fruits");
        case "Apple" -> System.out.println("A sweet red fruit");
        case "Orange" -> System.out.println("Round fruit");
        case "Grapes" -> System.out.println("Small fruit");
        default -> System.out.println("please enter a valid fruit");
    }
}







    
    }
    }
    