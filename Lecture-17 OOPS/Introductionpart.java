

public class Introductionpart {
    
    public static void main(String[] args) {
      int a =  5;  // int is not a class its primitive
      String b = "krish";   // but string is a class
//OOP introductions
//store 5 roll no

int[] numbers = new int[5];

//can you create some ds to store 5 names

String[] names = new String[5];

// try to store 5 students information roll no , marks, and name

float[] marks = new float[5];
int[] rollno = new int[5];
//IMP :)
//But I need to combine this all three things into single Entity 
// so this is were class are used
//IMP : class name must be starts with Capital letter


Student[] students = new Student[5];
//compile time         run time
Student kunal = new Student();
System.out.println(kunal);
    }
    //create a class , class is like a names group of properites and functions

   
}
 class Student{
        // it contains 3 properties rno, name , marks

        int rno;
        String name;
        float  marks;
    }
    //objects are instance of class

