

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


//Student[] students = new Student[5];
//compile time         run time
Student kunal = new Student();
System.out.println(kunal);
kunal.greeting();
kunal.changeName("ahill");

kunal.swap(10, 20);


}
    //create a class , class is like a names group of properites and functions

   
}
 class Student{
        // it contains 3 properties rno, name , marks

        int rno;
        String name;
        float  marks;


void greeting(){
    System.out.println("Hello ! My name is "+this.name);
}
void changeName(String newName){
    this.name = newName;
}
 void swap(int a, int b){
    int temp = a+b;
    a = temp-a;
    b=temp-b;

    System.out.println(a+" "+b);
}

       //it doens not need return type,the class itself is a return type for constructors
        Student(){// run when we create a object


 // we can't do like this if i have to add another like rahul
 // i have to make another constructor NO so we can use this.keyword
        this.rno = 13;
        this.name = "";
        this.marks = 90;

        }
    
    //objects are instance of class

/*
Constructors : It is a special type of function in the class
that runs when you create an object and it allocates some variables


    when we creating a object
    Student kunal = new Student(13,"Kunal",90);
    now kunal rno gives  13..so and so forth
*/


//Paramaterized new type of constructor

Student(int rno,String name, float marks){
    this.rno=rno;
    this.name = name;
    this.marks = marks;
}

//Final Keyword variable must be caps
//and if the vaariable is final we cant able to modify the values
// and final variables have to be initialized when it is declared

 
 }