import java.util.Scanner;

public class input{
    public static void main(String[] args){

        try (Scanner in = new Scanner(System.in)) {
            // System.out.print("Print some number :");
            // long rollno = input.nextLong();
            // System.out.println("you roll number is "+ rollno);
            // System.out.print("This is the big decimal right!! : ");
            // System.out.println(input.nextBigDecimal());
            System.out.print("The float value is :");
            float marks = in.nextFloat();
            System.out.println(marks);
        }


      
    }
}