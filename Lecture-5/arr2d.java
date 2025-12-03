import java.util.*;
public class arr2d {
    public static void main(String args[]){
        
  // Scanner in = new Scanner(System.in);
  // //     arr.length   1       2         3          4
  // // in indices     0         1        2         3
  // String arr[] = {"docker","king","vera levek","okay "};
  //             0<1 then enters into body and print that arr 


// Scanner inpu = new Scanner(System.in);
// System.out.print("Enter how many times that will be iterate :");
// int size = inpu.nextInt();
// int arra[] = new int[size];;
// inpu.nextLine();
// for(int i = 0; i<arra.length; i++){
//   System.out.print("Enter the number :");
//    arra[i] = inpu.nextInt(); 
//    ;

// } 
//  System.out.println(Arrays.toString(arra)); 
    
String[][] arr = new String[3][3];;
Scanner input = new Scanner(System.in);
int col,row;
for(row = 0;row< arr.length;row++){
  for(col = 0;col < arr[row].length;col++){
    arr[row][col] = input.next();
    System.out.println((Arrays.toString(arr)));
  }
}




    }
  }