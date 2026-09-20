import java.util.*;
public class randompractice {
 
    public static void main(String[] args) {
        

        Scanner sc = new Scanner(System.in);

        // int  n= sc.nextInt();
        String s = sc.next();

        // int[] arr = new int[n];

        // for (int i = 0; i < arr.length; i++) {
        //     arr[i] = sc.nextInt();
        // }

//         int first = Integer.MIN_VALUE;
//         int second = first;

//         for (int i = 0; i < arr.length; i++) {
//             if (arr[i] > first) {
//                 second = first;
//                 first = arr[i];
                
//             }
//             else if (arr[i] < first && second!=first && arr[i] > second) {
//                     second = arr[i];
//             }
//         }
// System.out.println(second);


// PALINDROME
// if (palindrome(arr, 0, arr.length - 1)) {
//     System.out.println("Palindrome");
// }
// else{ 
//     System.out.println("Not palindrome");
// }


//FREQUENCY OF NUMBERS
// Map<Integer,Integer> mp = new HashMap<>();

// for (int i = 0; i < arr.length; i++) {
//     mp.put(arr[i], mp.getOrDefault(arr[i] , 0) + 1 );

// }
// System.out.println(mp.values());


//PRIME
// if (prime(n)) {
//     System.out.println("PRIME");
// }
// else {
//     System.out.println("NOT PRIME");
// }

// // Find the factorial of a number using a loop.
// int fact  =1 ;

// for(int i = 1; i <= n; i++) {
//     fact *= i;
// }
// System.out.println(fact);

//Reverse a given number without converting it to a string.

// int rev= 0;
// while(n > 0){

//     int rem = n % 10;
//     rev = rev * 10 + rem;
//     n /= 10;
// }
// System.out.println(rev);

// Find the largest and smallest element in an array.

// int min = Integer.MAX_VALUE;
// int max = Integer.MIN_VALUE;

// for(int i = 0; i < arr.length; i++) {
//     min = Math.min(arr[i], min);
//     max = Math.max(arr[i], max);
// }
// System.out.println("MINIMUM  " + min + " MAXIMUM " + max);


// Remove duplicate elements from an array.

// Set<Integer> set = new HashSet<>();
// for(int i : arr){
//     set.add(i);
// }
// System.out.println(set);

// Check whether a given number is an Armstrong number.
//     int temp = n;
//     int ans = 0;
//     String s = Integer.toString(n);
//     int len = s.length();
//     while (n > 0) {
//         int rem = n % 10;
//         ans += Math.pow(rem, len);
//         n /= 10;

//     }
// System.out.println(ans == temp ? "YES ARMSTRONG" : "NO ARMSTRONG");

// Sort an array in ascending order without using built-in sorting functions.

// System.out.println(Arrays.toString(sort(arr)));

// Find the missing number from an array containing numbers from 1 to N.

// int total = n * (n + 1)/2;
// int sum = 0;

// for(int i = 0; i < arr.length; i++) {
//     sum+= arr[i];
// }
// System.out.println(total - sum);

// Count vowels, consonants, digits and spaces in a given string.
// int vow = 0;
// int cons = 0;
// int dig = 0;
// int space = 0;

// for (int i = 0; i < s.length(); i++) {
//     if (isvow(s.charAt(i))) { 
//         vow++; 
//     }
//     else if (Character.isDigit(s.charAt(i))) {
//         dig++;
//     }
//     else if (!isvow(s.charAt(i)) && Character.isLetter(s.charAt(i))) {
//         cons++;
//     }
//     else{
//         space++;
//     }

// }
// System.out.println("vowel " + vow + " consont "+cons +" digits are "+dig +" space is "+ space);

/*
### 🟡 Intermediate Questions

*1.* Given an array, find the *first non-repeating element*.

*2.* Given an array, find the *second most frequent element*.

*3.* Given a string, find the *first non-repeating character*.

*/

//  HashMap<Integer, Integer> mp = new HashMap<>();
//         for (int i = 0; i < n; i++) {
//             arr[i] = sc.nextInt();
//             mp.put(arr[i], mp.getOrDefault(arr[i], 0) + 1);
//         }
//         for (int i = 0; i < n; i++) {
//             if (mp.get(arr[i]) == 1) {
//                 System.out.println(arr[i]);
//                 return;
//             }
//         }

//         System.out.println("No non-repeating element");

Map<Character,Integer> mp = new HashMap<>();

for(int i = 0; i < s.length(); i++) mp.put(s.charAt(i), mp.getOrDefault(s.charAt(i), 0) + 1);

PriorityQueue<Character> pq = new PriorityQueue<>((a,b) -> (mp.get(b) - mp.get(a)));
pq.addAll(mp.keySet());


if (!pq.isEmpty()) {
    pq.poll();
}

System.out.println(!pq.isEmpty() ? mp.get(pq.poll()) : "not ready");



    }
    static boolean isvow(char c){

        return c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u';
    }
    static int[] sort(int[] arr) {

        for(int i = 0 ; i <arr.length; i++){
            for(int j = 0; j < arr.length - 1; j++) {
                if (arr[j] >= arr[i]) {
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp; 
                    
                }
            }
        }
   return arr; }

    static boolean prime(int n) {
        if (n == 0) {
            return false;
        }

        if (n == 2) {
            return true;
        }

        for(int i = 2;i * i<= n; i++) {
            if (n % i == 0) {
                return false;
            }
        }
    return true; }

    static boolean palindrome(int[] arr, int i ,int j) {

        while(i <= j){
            if (arr[i] != arr[j]) {
                return false;
            }
            i++;
            j--;
        }
return true;
    }
}
